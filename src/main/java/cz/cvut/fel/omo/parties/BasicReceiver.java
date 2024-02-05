package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.parties.acceptRequestStrategies.DecisionStrategy;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.interfaces.RequestReceiver;
import cz.cvut.fel.omo.storage.Storage;
import cz.cvut.fel.omo.transactions.*;
import cz.cvut.fel.omo.transactions.recordsEnums.ChannelType;
import cz.cvut.fel.omo.transactions.recordsEnums.Request;
import cz.cvut.fel.omo.transactions.recordsEnums.TransactionData;
import cz.cvut.fel.omo.transactions.recordsEnums.TransactionInvolvedParties;
import cz.cvut.fel.omo.transactions.TransactionReceiveResult;

public class BasicReceiver implements RequestReceiver {

    private final DecisionStrategy decisionStrategy;

    private final Party owner;

    public BasicReceiver(Party owner, DecisionStrategy decisionStrategy)
    {
        this.decisionStrategy = decisionStrategy;
        this.owner = owner;
    }


    @Override
    public TransactionReceiveResult receiveRequest(Request request)
    {
        Storage storage = owner.getStorage();

        if (!owner.canAccept(request.sender().getPartyType()) || !decisionStrategy.decide(request, storage))
        {
            return TransactionReceiveResult.createDeclinedTransaction();
        }

        Consignment consignment = storage.getSuitableConsignment(request.productType(),request.quantity());
        if (consignment!=null)
        {
            ChannelType type = request.productType().getChannelType();
            Channel channel = ChannelManager.getInstance().getChannelOfType(type);
            TransactionInvolvedParties parties = new TransactionInvolvedParties(request.sender(),owner);
            TransactionData data = new TransactionData(consignment, request.price());
            Transaction transaction = channel.createTransaction(parties, data, true);
            return TransactionReceiveResult.createAcceptedTransactionResult(transaction);
        }
        return TransactionReceiveResult.createImpossibleTransactionResult();
    }

}

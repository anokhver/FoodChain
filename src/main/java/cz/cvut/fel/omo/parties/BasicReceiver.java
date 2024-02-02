package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.parties.acceptRequestStrategies.DecisionStrategy;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.interfaces.RequestReceiver;
import cz.cvut.fel.omo.storage.Storage;
import cz.cvut.fel.omo.storage.StorageStrategy;
import cz.cvut.fel.omo.transactions.*;

public class BasicReceiver implements RequestReceiver {


    protected final Storage storage;
    private final DecisionStrategy decisionStrategy;

    private final Party owner;

    public BasicReceiver(Party owner, DecisionStrategy decisionStrategy, StorageStrategy storageStrategy)
    {
        storage = new Storage(storageStrategy);
        this.decisionStrategy = decisionStrategy;
        this.owner = owner;
    }


    @Override
    public TransactionReceiveResult receiveRequest(Request request)
    {

        if (!owner.canAccept(request.sender().getPartyType()) || !decisionStrategy.decide(request, storage))
        {
            return TransactionReceiveResult.createDeclinedTransaction();
        }

        if (storage.hasEnoughProduct(request.productType(),request.quantity()))
        {
            ChannelType type = request.productType().getChannelType();
            Channel channel = ChannelManager.getInstance().getChannelOfType(type);
            TransactionInvolvedParties parties = new TransactionInvolvedParties(request.sender(),owner);
            TransactionData data = new TransactionData(type, request.quantity(), request.currentDuration(), request.price());
            Transaction transaction = channel.createTransaction(parties, data);
            return TransactionReceiveResult.createAcceptedTransactionResult(transaction);
        }
        return TransactionReceiveResult.createImpossibleTransactionResult();
    }

    @Override
    public Storage getStorage()
    {
        return storage;
    }
}

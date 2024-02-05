package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.parties.acceptRequestStrategies.DecisionStrategy;
import cz.cvut.fel.omo.parties.interfaces.*;
import cz.cvut.fel.omo.proccesesData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.storage.StorageStrategy;
import cz.cvut.fel.omo.transactions.*;
import cz.cvut.fel.omo.transactions.recordsEnums.ChannelType;
import cz.cvut.fel.omo.transactions.recordsEnums.Request;
import cz.cvut.fel.omo.transactions.recordsEnums.TransactionData;
import cz.cvut.fel.omo.transactions.recordsEnums.TransactionInvolvedParties;
import cz.cvut.fel.omo.transactions.TransactionReceiveResult;

public class Seller extends Party implements RequestManager, RequestSender
{
    private final RequestReceiver receiver;
    private final RequestSender sender;

    public Seller(DecisionStrategy decisionStrategy, StorageStrategy storageStrategy, int money, SecurityReportGenerator securityReportGenerator)
    {
        super(PartyType.enSELLER, "sellerCon.json",storageStrategy, money, securityReportGenerator);
        this.sender = new BasicSender();
        receiver=new BasicReceiver(this, decisionStrategy);
    }
    @Override
    public Transaction manageRequest(Request request)
    {
        TransactionReceiveResult result =  receiver.receiveRequest(request);
        if (result.isAccepted())
        {
            return result.getTransaction();
        }
        if (result.isDeclined())
        {
            return null;
        }

        Request newRequest = new Request(this, request.productType(), request.quantity(),
                request.price()-priceDifference);
        if (newRequest.price()<=0)
            return null;
        Transaction previousTransactionInChain = sendRequest(newRequest);
        if (previousTransactionInChain == null)
            return null;

        ChannelType type = request.productType().getChannelType();
        Channel channel = ChannelManager.getInstance().getChannelOfType(type);
        TransactionInvolvedParties parties = new TransactionInvolvedParties(request.sender(),this);
        TransactionData data = new TransactionData(previousTransactionInChain.getData().product(), request.price());
        Transaction transaction = channel.createTransaction(parties, data,false);
        previousTransactionInChain.addObserver(transaction);
        return transaction;
    }

    @Override
    public Transaction sendRequest(Request request)
    {
        return sender.sendRequest(request);
    }
}

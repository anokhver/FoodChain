package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.food.FoodProduct;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.interfaces.RequestManager;
import cz.cvut.fel.omo.parties.interfaces.RequestReceiver;
import cz.cvut.fel.omo.parties.interfaces.RequestSender;
import cz.cvut.fel.omo.storage.StorageStrategy;
import cz.cvut.fel.omo.transactions.*;

public class Processor extends Party implements RequestManager
{
    private final RequestReceiver receiver;
    private final RequestSender sender;

    public Processor(DecisionStrategy decisionStrategy, StorageStrategy storageStrategy)
    {
        this.sender = new BasicSender();
        receiver=new BasicReceiver(decisionStrategy, storageStrategy);
    }
    @Override
    public Transaction manageRequest(Request request)
    {
//        if (!decisionStrategy.decide(request, storage))
//        {
//            return null;
//        }
//        Transaction transaction;
//        if (storage.getProductQuantity((FoodProduct)request.product())>=request.quantity())
//        {
//            ChannelType type = ((FoodProduct) request.product()).getChannelType();
//            Channel channel = ChannelManager.getInstance().getChannelOfType(type);
//            TransactionInvolvedParties parties = new TransactionInvolvedParties(this,request.sender());
//            TransactionData data = new TransactionData(type, request.quantity(), request.currentDuration(), request.price());
//            transaction = channel.createTransaction(parties, data);
//        }
//        else
//        {
//            Request newRequest = new Request(this, request.product(), request.quantity(),
//                                            request.maxDuration(), request.currentDuration()+1,
//                                            request.price());
//            transaction = sendRequest(newRequest);
//        }
//        return transaction;

    }

    @Override
    public Transaction sendRequest(Request request)
    {
        ChannelType type = ((FoodProduct) request.product()).getChannelType();
        Channel channel = ChannelManager.getInstance().getChannelOfType(type);
        return channel.receiveRequest(request);
    }
}

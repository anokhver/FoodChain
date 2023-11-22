package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.food.FoodProduct;
import cz.cvut.fel.omo.parties.interfaces.RequestReceiver;
import cz.cvut.fel.omo.storage.Storage;
import cz.cvut.fel.omo.storage.StorageStrategy;
import cz.cvut.fel.omo.transactions.*;

public class BasicReceiver implements RequestReceiver {


    protected final Storage storage;
    private final DecisionStrategy decisionStrategy;

    public BasicReceiver(DecisionStrategy decisionStrategy, StorageStrategy storageStrategy)
    {
        storage = new Storage(storageStrategy);
        this.decisionStrategy = decisionStrategy;
    }

    @Override
    public Transaction recieveRequest(Request request)
    {
        if (!decisionStrategy.decide(request, storage))
        {
            return null;
        }
        Transaction transaction = null;
        if (storage.getProductQuantity((FoodProduct)request.product())>=request.quantity())
        {
            ChannelType type = ((FoodProduct) request.product()).getChannelType();
            Channel channel = ChannelManager.getInstance().getChannelOfType(type);
            TransactionInvolvedParties parties = new TransactionInvolvedParties(this,request.sender());
            TransactionData data = new TransactionData(type, request.quantity(), request.currentDuration(), request.price());
            transaction = channel.createTransaction(parties, data);
        }
        return transaction;
    }
}

package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.food.FoodProduct;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.interfaces.RequestManager;
import cz.cvut.fel.omo.parties.interfaces.RequestReceiver;
import cz.cvut.fel.omo.parties.interfaces.RequestSender;
import cz.cvut.fel.omo.storage.StorageStrategy;
import cz.cvut.fel.omo.transactions.*;

public class Producer extends Party implements RequestManager
{
    private final RequestReceiver receiver;

    public Producer(DecisionStrategy decisionStrategy, StorageStrategy storageStrategy)
    {
        receiver=new BasicReceiver(this, decisionStrategy, storageStrategy);
    }
    @Override
    public Transaction manageRequest(Request request)
    {
        TransactionReceiveResult result =  receiver.recieveRequest(request);
        if (result.isAccepted())
        {
            return result.getTransaction();
        }
        return null;
    }
}

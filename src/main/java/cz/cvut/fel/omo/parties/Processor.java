package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.food.FoodProduct;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.interfaces.RequestManager;
import cz.cvut.fel.omo.parties.interfaces.RequestReceiver;
import cz.cvut.fel.omo.parties.interfaces.RequestSender;
import cz.cvut.fel.omo.storage.StorageStrategy;
import cz.cvut.fel.omo.transactions.*;

public class Processor extends Party implements RequestManager, RequestSender
{
    private final RequestReceiver receiver;
    private final RequestSender sender;

    public Processor(DecisionStrategy decisionStrategy, StorageStrategy storageStrategy)
    {
        this.sender = new BasicSender();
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
        if (result.isDeclined())
        {
            return null;
        }

        Request newRequest = new Request(this, request.product(), request.quantity(),
                                            request.maxDuration(), request.currentDuration()+1,
                                            request.price());
        return sendRequest(newRequest);
    }

    @Override
    public Transaction sendRequest(Request request)
    {
        return sender.sendRequest(request);
    }
}

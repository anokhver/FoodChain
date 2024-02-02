package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.food.Consignment;
import cz.cvut.fel.omo.parties.acceptRequestStrategies.DecisionStrategy;
import cz.cvut.fel.omo.parties.interfaces.*;
import cz.cvut.fel.omo.storage.StorageStrategy;
import cz.cvut.fel.omo.transactions.*;


public class Processor extends Party implements RequestManager, RequestSender
{
    private final RequestReceiver receiver;
    private final RequestSender sender;

    public Processor(DecisionStrategy decisionStrategy, StorageStrategy storageStrategy)
    {
        super(PartyType.enPROCESSOR, "processorCon.json");
        this.sender = new BasicSender();
        receiver=new BasicReceiver(this, decisionStrategy, storageStrategy);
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
                                            request.maxDuration(), request.currentDuration()+1,
                                            request.price());
        return sendRequest(newRequest);
    }

    @Override
    public Transaction sendRequest(Request request)
    {
        return sender.sendRequest(request);
    }


    //TODO manage every tick action
    //TODO make the processing
    private void process()
    {

    }
}

package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.SingletonLogger;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.interfaces.RequestManager;
import cz.cvut.fel.omo.parties.interfaces.RequestReceiver;
import cz.cvut.fel.omo.parties.interfaces.RequestSender;
import cz.cvut.fel.omo.storage.StorageStrategy;
import cz.cvut.fel.omo.transactions.*;

import java.util.logging.Level;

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
        SingletonLogger.getInstance().log(Level.INFO, "Processor received request");

        TransactionReceiveResult result =  receiver.receiveRequest(request);

        if (result.isAccepted())
        {
            SingletonLogger.getInstance().log(Level.INFO, "Accepted request on " + request.productType().toString() + " " + request.quantity());
            return result.getTransaction();
        }
        if (result.isDeclined())
        {
            SingletonLogger.getInstance().log(Level.INFO, "Declined request on " + request.productType().toString() + " " + request.quantity());
            return null;
        }

        SingletonLogger.getInstance().log(Level.INFO, "Getting resources for request on " + request.productType().toString() + " " + request.quantity());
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
}

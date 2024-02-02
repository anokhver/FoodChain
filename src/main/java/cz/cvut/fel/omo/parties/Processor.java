package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.parties.acceptRequestStrategies.DecisionStrategy;
import cz.cvut.fel.omo.parties.interfaces.*;
import cz.cvut.fel.omo.food.Consignment;
import cz.cvut.fel.omo.food.ProductType;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.interfaces.RequestManager;
import cz.cvut.fel.omo.parties.interfaces.RequestReceiver;
import cz.cvut.fel.omo.parties.interfaces.RequestSender;
import cz.cvut.fel.omo.storage.Storage;
import cz.cvut.fel.omo.storage.StorageStrategy;
import cz.cvut.fel.omo.transactions.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class Processor extends Party implements RequestManager, RequestSender
{
    private final RequestReceiver receiver;
    private final RequestSender sender;

    private final ProcessingStrategy processingStrategy;

    public Processor(DecisionStrategy decisionStrategy, StorageStrategy storageStrategy, ProcessingStrategy processingStrategy)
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

    private void process()
    {
        Storage storage = receiver.getStorage();
        ProductType initial = processingStrategy.getInitialProductType();
        List<Consignment> consignments = storage.getAllConsignments();
        for (var cons : consignments)
        {
            if (cons.getFoodType().equals(initial))
            {
                processingStrategy.process(cons);
            }
        }
    }

    @Override
    public Transaction sendRequest(Request request)
    {
        return sender.sendRequest(request);
    }

    @Override
    public void OnTransactionEnded(Transaction transaction)
    {

    }
}

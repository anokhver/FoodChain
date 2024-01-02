package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.SingletonLogger;
import cz.cvut.fel.omo.comunication.MessageType;
import cz.cvut.fel.omo.comunication.Observer;
import cz.cvut.fel.omo.parties.acceptRequestStrategies.DecisionStrategy;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.interfaces.PartyType;
import cz.cvut.fel.omo.parties.interfaces.RequestManager;
import cz.cvut.fel.omo.parties.interfaces.RequestReceiver;
import cz.cvut.fel.omo.parties.productionStrategies.ProductionStrategy;
import cz.cvut.fel.omo.storage.Storage;
import cz.cvut.fel.omo.storage.StorageStrategy;
import cz.cvut.fel.omo.transactions.*;

import java.util.logging.Level;

public class Producer extends Party implements RequestManager, Observer
{
    private final RequestReceiver receiver;
    private final ProductionStrategy productionStrategy;


    public Producer(DecisionStrategy decisionStrategy, StorageStrategy storageStrategy, ProductionStrategy productionStrategy)
    {
        super(PartyType.enPRODUCER, "producerCon.json");
        this.productionStrategy = productionStrategy;
        receiver=new BasicReceiver(this, decisionStrategy, storageStrategy);
    }

    @Override
    public Transaction manageRequest(Request request)
    {
        if(!this.allowRequestAccept.contains(request.sender().getPartyType()))
        {
            System.out.println(request.sender().toString() + " IS FORBIDDEN TO LISTEN TO AHAHHAHAh");
            return null;
        }
        TransactionReceiveResult result = receiver.receiveRequest(request);
        if (result.isAccepted())
        {
            SingletonLogger.getInstance().log(Level.INFO, "Accepted request on " + request.productType().toString() + " " + request.quantity());
            return result.getTransaction();
        }
        return null;
    }

    private void produce()
    {
        Storage storage = receiver.getStorage();
        productionStrategy.produce(storage);
    }


    @Override
    public void OnNotified(Object sender, MessageType type, Object data)
    {
        if (type == MessageType.Tick)
        {
            produce();
        }
    }
}

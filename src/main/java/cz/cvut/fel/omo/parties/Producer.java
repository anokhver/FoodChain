package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.MessageType;
import cz.cvut.fel.omo.Observer;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.interfaces.RequestManager;
import cz.cvut.fel.omo.parties.interfaces.RequestReceiver;
import cz.cvut.fel.omo.storage.Storage;
import cz.cvut.fel.omo.storage.StorageStrategy;
import cz.cvut.fel.omo.transactions.*;

public class Producer extends Party implements RequestManager, Observer
{
    private final RequestReceiver receiver;
    private final ProductionStrategy productionStrategy;

    public Producer(DecisionStrategy decisionStrategy, StorageStrategy storageStrategy, ProductionStrategy productionStrategy)
    {
        this.productionStrategy = productionStrategy;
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

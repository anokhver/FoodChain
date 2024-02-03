package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.comunication.MessageType;
import cz.cvut.fel.omo.comunication.Observer;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.interfaces.PartyType;
import cz.cvut.fel.omo.parties.interfaces.RequestSender;
import cz.cvut.fel.omo.storage.StorageStrategy;
import cz.cvut.fel.omo.transactions.Request;
import cz.cvut.fel.omo.transactions.Transaction;

public class Consumer extends Party implements RequestSender, Observer
{
    private final RequestSender sender = new BasicSender();

    public Consumer(StorageStrategy storageStrategy)
    {
        super(PartyType.enCONSUMER, "consumerCon.json", storageStrategy);
    }

    @Override
    public Transaction sendRequest(Request request)
    {
        return sender.sendRequest(request);
    }

    private void generateRequest()
    {
        //TODO replace this mock method with some request generation

        ProductType productType = ProductType.Wheat;
        int quantity = 7;
        int maxDuration = 3;
        int price = 10;
        Request request = new Request(this, productType, quantity, maxDuration, 0, price);
        sendRequest(request);
    }

    @Override
    public void OnNotified(Object sender, MessageType type, Object data)
    {
        if (type==MessageType.Tick)
        {
            generateRequest();
        }
    }


    /*  TODO list of requests every tick will geenrate new request
    *   if reuests returns unwanted and undone resent it after some time
    */

}

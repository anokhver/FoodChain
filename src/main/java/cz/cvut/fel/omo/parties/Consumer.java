package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.SingletonLogger;
import cz.cvut.fel.omo.comunication.MessageType;
import cz.cvut.fel.omo.comunication.Observer;
import cz.cvut.fel.omo.food.ProductType;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.interfaces.RequestSender;
import cz.cvut.fel.omo.transactions.Request;
import cz.cvut.fel.omo.transactions.Transaction;

import java.util.logging.Level;

public class Consumer extends Party implements RequestSender, Observer
{
    private RequestSender sender = new BasicSender();
    @Override
    public Transaction sendRequest(Request request)
    {
        return sender.sendRequest(request);
    }

    private void generateRequest()
    {
        //TODO replace this mock method with some request generation

        ProductType productType = ProductType.Wheat;
        int quantity = 10;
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
            SingletonLogger.getInstance().log(Level.INFO, "Consumer ticked");
        }
    }


    /*  TODO list of requests every tick will geenrate new request
    *   if reuests returns unwanted and undone resent it after some time
    */

}

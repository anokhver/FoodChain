package cz.cvut.fel.omo.transactions;

import cz.cvut.fel.omo.MessageType;
import cz.cvut.fel.omo.Observer;
import cz.cvut.fel.omo.parties.interfaces.RequestReceiver;

import java.util.ArrayList;
import java.util.List;

public class Channel implements Observer
{
    private Transaction lastTransaction = null;
    Channel(ChannelType chanelType)
    {
        this.channelType=chanelType;
    }
    private ChannelType channelType;
    private List<RequestReceiver> listeners = new ArrayList<>();

    public void addListener(RequestReceiver receiver)
    {
        listeners.add(receiver);
    }

    public void removeListener(RequestReceiver receiver)
    {
        listeners.remove(receiver);
    }

    public Transaction receiveRequest(Request request)
    {
        for (RequestReceiver listener : listeners)
        {
            Transaction response = listener.manageRequest(request);
            if (response!=null)
            {
                return response;
            }
        }
        return null;
    }

    public Transaction createTransaction(TransactionInvolvedParties parties, TransactionData data)
    {
        Transaction transaction = new Transaction(parties, data);
        transaction.addObserver(this);
        return transaction;
    }

    @Override
    public void OnNotified(Object sender, MessageType type, Object data)
    {
        if (type == MessageType.TransactionConfirmed)
        {
            Transaction transaction = (Transaction)sender;
            transaction.setPreviousTransaction(lastTransaction);
            lastTransaction=transaction;
        }
    }
}

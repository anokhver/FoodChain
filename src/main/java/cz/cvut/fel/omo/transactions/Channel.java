package cz.cvut.fel.omo.transactions;

import cz.cvut.fel.omo.SingletonLogger;
import cz.cvut.fel.omo.comunication.MessageType;
import cz.cvut.fel.omo.comunication.Observer;
import cz.cvut.fel.omo.parties.Consumer;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.parties.interfaces.RequestManager;
import cz.cvut.fel.omo.transactions.recordsEnums.ChannelType;
import cz.cvut.fel.omo.transactions.recordsEnums.Request;
import cz.cvut.fel.omo.transactions.recordsEnums.TransactionData;
import cz.cvut.fel.omo.transactions.recordsEnums.TransactionInvolvedParties;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Channel implements Observer
{
    private final int observerPriority = 4;
    protected Transaction lastTransaction = null;
    protected ChannelType channelType;
    protected List<RequestManager> listeners = new ArrayList<>();
    private static final Logger logger = SingletonLogger.getInstance();

    Channel(ChannelType chanelType)
    {
        this.channelType=chanelType;
    }

    public void addListener(RequestManager receiver)
    {
        listeners.add(receiver);
    }

    public void removeListener(RequestManager receiver)
    {
        listeners.remove(receiver);
    }


    public Transaction receiveRequest(Request request)
    {
        for (RequestManager listener : listeners)
        {
            Transaction response = listener.manageRequest(request);
            if (response!=null)
            {
                return response;
            }
        }
        return null;
    }

    public Transaction createTransaction(TransactionInvolvedParties parties, TransactionData data, boolean executeImmediately)
    {
        List<Observer> transactionObservers = new ArrayList<>();
        transactionObservers.add(this);
        Transaction transaction = new Transaction(parties, data, executeImmediately, transactionObservers);
        if (parties.sender() instanceof Consumer && !data.product().getProductType().equals(ProductType.Money))
        {
            logger.log(Level.INFO, "Created transaction leading to consumer\n");
        }
        if (parties.receiver() instanceof Consumer)
        {
            logger.log(Level.INFO, "Consumer is receiver\n");
        }
        if (!data.product().getProductType().equals(ProductType.Money))
        {
            Channel moneyChannel = ChannelManager.getInstance().getChannelOfType(ChannelType.Money);
            transaction.addObserver(moneyChannel);
        }

        return transaction;
    }



    @Override
    public int getPriority()
    {
        return observerPriority;
    }

    @Override
    public void OnNotified(Object sender, MessageType type, Object data)
    {
        if (type == MessageType.TransactionStarted &&
                sender instanceof Transaction transaction &&
                ((Transaction) sender).getData().product().getProductType().getChannelType().equals(channelType))
        {
            transaction.setPreviousTransaction(lastTransaction);
            lastTransaction=transaction;
        }

    }

    public Transaction getLastTransaction()
    {
        return lastTransaction;
    }
}

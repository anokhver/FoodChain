package cz.cvut.fel.omo.transactions;

import cz.cvut.fel.omo.SingletonLogger;
import cz.cvut.fel.omo.comunication.MessageType;
import cz.cvut.fel.omo.comunication.Observable;
import cz.cvut.fel.omo.comunication.Observer;
import cz.cvut.fel.omo.comunication.SimpleObservable;
import cz.cvut.fel.omo.parties.Consumer;
import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.time.TimeManager;
import cz.cvut.fel.omo.transactions.recordsEnums.TransactionData;
import cz.cvut.fel.omo.transactions.recordsEnums.TransactionInvolvedParties;
import cz.cvut.fel.omo.transactions.recordsEnums.TransactionState;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class Transaction implements Observable, Observer
{
    private final int observerPriority = 3;
    private Transaction previousTransaction;
    private final TransactionInvolvedParties involvedParties;
    private final TransactionData data;
    private TransactionState state = TransactionState.Waiting;
    private final Observable observable = new SimpleObservable();
    private int elapsedDuration = 0;
    private final int duration;
    private final String id;
    private Integer startTime = null;
    private Integer endTime = null;
    private static final Logger logger = SingletonLogger.getInstance();

    Transaction(TransactionInvolvedParties involvedParties, TransactionData data, boolean executeImmediately, List<Observer> observers)
    {
        id = java.util.UUID.randomUUID().toString();
        this.involvedParties=involvedParties;
        this.data=data;

        if (observers!=null)
        {
            for (var observer : observers)
            {
                addObserver(observer);
            }
        }

        if (data.product().getProductType().equals(ProductType.Money))
        {
            duration = 0;
        }
        else
        {
            duration = 2;
        }
        if (executeImmediately)
            startExecution();
    }
    void setPreviousTransaction(Transaction transaction)
    {
        previousTransaction = transaction;
    }

    private void startExecution()
    {
        startTime = TimeManager.getInstance().getCurrentTime();
        if (data.product().getProductType().equals(ProductType.Money))
        {
            logger.log(Level.INFO, "Money transaction started\n");
        }
        else
        {
            logger.log(Level.INFO, "Transaction started\n");
        }

        state=TransactionState.InProgress;
        TimeManager.getInstance().addObserver(this);
        notifyObservers(this, MessageType.TransactionStarted, null);
        progressTransaction();
    }

    private void progressTransaction()
    {
        logger.log(Level.INFO, "Transaction progressed\n");
        if (state!=TransactionState.InProgress)
        {
            return;
        }
        elapsedDuration++;
        if (elapsedDuration>=duration)
        {
            endTransaction();
        }
    }

    private void endTransaction()
    {
        endTime = TimeManager.getInstance().getCurrentTime();
        logger.log(Level.INFO, "Transaction ended\n");
        state = TransactionState.Executed;
        TimeManager.getInstance().removeObserver(this);
        if (involvedParties.sender() instanceof Consumer )
        {
            logger.log(Level.INFO, "Consignment " + ((Consignment)data.product()).getId() + " delivered to consumer\n");
        }
        involvedParties.sender().receiveProduct(data.product());
        involvedParties.receiver().giveProduct(data.product());

        notifyObservers(this,MessageType.TransactionEnded, null);

    }

    @Override
    public void addObserver(Observer observer)
    {
        observable.addObserver(observer);
    }

    @Override
    public void removeObserver(Observer observer)
    {
        observable.removeObserver(observer);
    }

    @Override
    public void notifyObservers(Object sender, MessageType type, Object data)
    {
        observable.notifyObservers(sender,type,data);
    }

    @Override
    public int getPriority()
    {
        return observerPriority;
    }

    @Override
    public void OnNotified(Object sender, MessageType type, Object data)
    {
        if (type==MessageType.TransactionEnded) //Previous transaction in chain ended and notified next to start execution
        {
            startExecution();
        }
        if (type == MessageType.Tick)
        {
            progressTransaction();
        }

    }

    public String getId() {
        return id;
    }

    public TransactionData getData() { return data; }
    public TransactionInvolvedParties getInvolvedParties() { return involvedParties; }

    public Transaction getPreviousTransaction()
    {
        return previousTransaction;
    }

    public Integer getStartTime()
    {
        return startTime;
    }

    public Integer getEndTime()
    {
        return endTime;
    }
}

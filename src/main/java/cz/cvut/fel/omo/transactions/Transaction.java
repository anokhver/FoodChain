package cz.cvut.fel.omo.transactions;

import cz.cvut.fel.omo.SingletonLogger;
import cz.cvut.fel.omo.comunication.MessageType;
import cz.cvut.fel.omo.comunication.Observable;
import cz.cvut.fel.omo.comunication.Observer;
import cz.cvut.fel.omo.comunication.SimpleObservable;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.time.TimeManager;

import java.util.logging.Level;

public final class Transaction implements Observable, Observer
{
    private Transaction previousTransaction;
    private final TransactionInvolvedParties involvedParties;
    private final TransactionData data;
    private TransactionState state = TransactionState.Waiting;
    private final Observable observable = new SimpleObservable();
    private int elapsedDuration = 0;
    private final int duration;
    private final String id;

    Transaction(TransactionInvolvedParties involvedParties, TransactionData data, boolean executeImmediately)
    {
        id = java.util.UUID.randomUUID().toString();
        this.involvedParties=involvedParties;
        this.data=data;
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
        if (data.product().getProductType().equals(ProductType.Money))
        {
            SingletonLogger.getInstance().log(Level.INFO, "Money transaction started");
        }
        else
        {
            SingletonLogger.getInstance().log(Level.INFO, "Transaction started");
        }

        state=TransactionState.InProgress;
        TimeManager.getInstance().addObserver(this);
        notifyObservers(this, MessageType.TransactionStarted, null);
        progressTransaction();
    }

    private void progressTransaction()
    {
        SingletonLogger.getInstance().log(Level.INFO, "Transaction progressed");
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
        SingletonLogger.getInstance().log(Level.INFO, "Transaction ended");
        state = TransactionState.Executed;
        TimeManager.getInstance().removeObserver(this);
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
}

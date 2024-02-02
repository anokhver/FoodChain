package cz.cvut.fel.omo.transactions;

import cz.cvut.fel.omo.comunication.MessageType;
import cz.cvut.fel.omo.comunication.Observable;
import cz.cvut.fel.omo.comunication.Observer;
import cz.cvut.fel.omo.comunication.SimpleObservable;
import cz.cvut.fel.omo.time.TimeManager;

public final class Transaction implements Observable, Observer
{
    private Transaction previousTransaction;
    private final TransactionInvolvedParties involvedParties;
    private final TransactionData data;
    private TransactionState state = TransactionState.Waiting;
    private final Observable observable = new SimpleObservable();
    private int elapsedDuration = 0;
    Transaction(TransactionInvolvedParties involvedParties, TransactionData data)
    {
        this.involvedParties=involvedParties;
        this.data=data;
    }
    void setPreviousTransaction(Transaction transaction)
    {
        previousTransaction = transaction;
    }

    private void startExecution()
    {
        state=TransactionState.InProgress;
        TimeManager.getInstance().addObserver(this);
        notifyObservers(this, MessageType.TransactionStarted, null);
    }

    private void progressTransaction()
    {
        if (state!=TransactionState.InProgress)
        {
            return;
        }
        elapsedDuration++;
        if (elapsedDuration>=data.duration())
        {
            endTransaction();
        }
    }

    private void endTransaction()
    {
        state = TransactionState.Executed;
        TimeManager.getInstance().removeObserver(this);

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
}

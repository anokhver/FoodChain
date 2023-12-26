package cz.cvut.fel.omo.transactions;

import cz.cvut.fel.omo.comunication.MessageType;
import cz.cvut.fel.omo.comunication.Observable;
import cz.cvut.fel.omo.comunication.Observer;
import cz.cvut.fel.omo.comunication.SimpleObservable;

public final class Transaction implements Observable, Observer
{
    private Transaction previousTransaction;
    private final TransactionInvolvedParties involvedParties;
    private final TransactionData data;
    private boolean isWaiting = true;
    private final Observable observable = new SimpleObservable();
    Transaction(TransactionInvolvedParties involvedParties, TransactionData data)
    {
        this.involvedParties=involvedParties;
        this.data=data;
    }
    void setPreviousTransaction(Transaction transaction)
    {
        previousTransaction = transaction;
    }

    private void executeTransaction()
    {
        isWaiting = false;
        //TODO executionLogic
        notifyObservers(this, MessageType.TransactionEnded, null);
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
        executeTransaction();
    }
}

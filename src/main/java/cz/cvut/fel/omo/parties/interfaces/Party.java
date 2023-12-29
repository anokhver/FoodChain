package cz.cvut.fel.omo.parties.interfaces;

import cz.cvut.fel.omo.storage.Storage;
import cz.cvut.fel.omo.transactions.Transaction;

public abstract class Party
{
    //TODO: new abstracts for consumer and everybody else
    private int money;
    public abstract void OnTransactionEnded(Transaction transaction);
}

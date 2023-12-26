package cz.cvut.fel.omo.parties.interfaces;

import cz.cvut.fel.omo.transactions.Request;
import cz.cvut.fel.omo.transactions.Transaction;

public interface RequestSender
{
    public Transaction sendRequest(Request request);
}

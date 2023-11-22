package cz.cvut.fel.omo.parties.interfaces;

import cz.cvut.fel.omo.transactions.Request;
import cz.cvut.fel.omo.transactions.Transaction;

public interface RequestSender
{
    Transaction sendRequest(Request request);
}

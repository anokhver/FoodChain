package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.transactions.Request;
import cz.cvut.fel.omo.transactions.Transaction;

public interface RequestReceiver
{
    Transaction receiveRequest(Request request);
}

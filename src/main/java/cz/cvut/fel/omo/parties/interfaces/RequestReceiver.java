package cz.cvut.fel.omo.parties.interfaces;

import cz.cvut.fel.omo.transactions.recordsEnums.Request;
import cz.cvut.fel.omo.transactions.TransactionReceiveResult;

public interface RequestReceiver
{
    TransactionReceiveResult receiveRequest(Request request);
}

package cz.cvut.fel.omo.parties.interfaces;

import cz.cvut.fel.omo.storage.Storage;
import cz.cvut.fel.omo.transactions.Request;
import cz.cvut.fel.omo.transactions.TransactionReceiveResult;

public interface RequestReceiver
{
    TransactionReceiveResult receiveRequest(Request request);

    Storage getStorage();
}

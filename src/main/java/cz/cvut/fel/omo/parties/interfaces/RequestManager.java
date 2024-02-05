package cz.cvut.fel.omo.parties.interfaces;

import cz.cvut.fel.omo.transactions.recordsEnums.Request;
import cz.cvut.fel.omo.transactions.Transaction;

public interface RequestManager
{
    Transaction manageRequest(Request request);
}

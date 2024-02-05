package cz.cvut.fel.omo.parties.acceptRequestStrategies;

import cz.cvut.fel.omo.storage.Storage;
import cz.cvut.fel.omo.transactions.recordsEnums.Request;


/**
 * Strategy that accepts the request if possible
 */
public class AcceptIfPossibleStrategy implements DecisionStrategy
{
    @Override
    public boolean decide(Request request, Storage storage)
    {
        return true;
    }
}

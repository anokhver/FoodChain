package cz.cvut.fel.omo.parties.acceptRequestStrategies;

import cz.cvut.fel.omo.parties.acceptRequestStrategies.DecisionStrategy;
import cz.cvut.fel.omo.storage.Storage;
import cz.cvut.fel.omo.transactions.Request;

public class AcceptIfPossibleStrategy implements DecisionStrategy
{
    @Override
    public boolean decide(Request request, Storage storage)
    {
        //TODO implement
        return true;
    }
}

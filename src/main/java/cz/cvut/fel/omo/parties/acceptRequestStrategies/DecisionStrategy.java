package cz.cvut.fel.omo.parties.acceptRequestStrategies;

import cz.cvut.fel.omo.storage.Storage;
import cz.cvut.fel.omo.transactions.recordsEnums.Request;

public interface DecisionStrategy
{
    boolean decide(Request request, Storage storage);

    //TODO at least one basic strategy
}

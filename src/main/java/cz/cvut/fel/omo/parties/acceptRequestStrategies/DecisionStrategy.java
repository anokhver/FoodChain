package cz.cvut.fel.omo.parties.acceptRequestStrategies;

import cz.cvut.fel.omo.storage.Storage;
import cz.cvut.fel.omo.transactions.recordsEnums.Request;

/**
 * Interface for decision strategies
 * during the request acceptance
 */
public interface DecisionStrategy
{
    boolean decide(Request request, Storage storage);
}

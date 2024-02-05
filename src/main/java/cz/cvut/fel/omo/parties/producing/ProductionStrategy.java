package cz.cvut.fel.omo.parties.producing;

import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.storage.Storage;

import java.util.Optional;

/**
 * Interface representing production strategy
 */
public interface ProductionStrategy
{
    Optional<Consignment> produce(Storage storage, ProductionInfo productionInfo);
}

package cz.cvut.fel.omo.parties.productionStrategies;

import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.storage.Storage;

import java.util.Optional;

public interface ProductionStrategy
{
    public Optional<Consignment> produce(Storage storage, ProductionInfo productionInfo);
}

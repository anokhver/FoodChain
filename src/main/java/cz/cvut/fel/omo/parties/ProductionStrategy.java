package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.storage.Storage;

public interface ProductionStrategy
{
    public void produce(Storage storage);
}

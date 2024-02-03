package cz.cvut.fel.omo.storage;

import cz.cvut.fel.omo.sendable.Consignment;

import java.util.List;

public class LongTermStorageStrategy extends AbstractStorageStrategy
{
    public LongTermStorageStrategy() {
        super(StorageType.LongTermStorage, "storageStrategyCon.json");
    }

    @Override
    public void oneDayPass() {

    }

    @Override
    public void trowAwayExpired(List<Consignment> consignments) {

    }
}

package cz.cvut.fel.omo.storage;

import cz.cvut.fel.omo.sendable.Consignment;

import java.util.List;


public class ShortTermStorageStrategy extends AbstractStorageStrategy
{
    public ShortTermStorageStrategy() {
        super(StorageType.ShortTermStorage, "storageStrategyCon");
    }

    @Override
    public void oneDayPass() {

    }

    @Override
    public void trowAwayExpired(List<Consignment> consignments) {

    }
}

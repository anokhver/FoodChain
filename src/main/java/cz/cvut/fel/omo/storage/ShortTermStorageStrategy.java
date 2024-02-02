package cz.cvut.fel.omo.storage;

import cz.cvut.fel.omo.food.Consignment;

import java.util.List;

public class ShortTermStorageStrategy extends AbstractStorageStrategy
{
    public ShortTermStorageStrategy() {
        super(StorageType.ShortTermStorage, "StorageStrategyCon");
    }

    @Override
    public void oneDayPass() {

    }

    @Override
    public void trowAwayExpired(List<Consignment> consignments) {

    }
}

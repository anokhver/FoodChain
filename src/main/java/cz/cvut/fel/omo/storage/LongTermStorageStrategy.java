package cz.cvut.fel.omo.storage;


public class LongTermStorageStrategy extends AbstractStorageStrategy
{
    public LongTermStorageStrategy() {
        super(StorageType.LongTermStorage, "storageStrategyCon.json");
    }

}

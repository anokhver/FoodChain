package cz.cvut.fel.omo.storage;


public class ShortTermStorageStrategy extends AbstractStorageStrategy
{
    public ShortTermStorageStrategy() {
        super(StorageType.ShortTermStorage, "storageStrategyCon.json");
    }

}

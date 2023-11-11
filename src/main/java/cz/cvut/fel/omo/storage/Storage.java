package cz.cvut.fel.omo.storage;

public class Storage
{
    private StorageStrategy storageStrategy;
    public Storage(StorageStrategy storageStrategy)
    {
        this.storageStrategy = storageStrategy;
    }
}

package cz.cvut.fel.omo.storage;

import cz.cvut.fel.omo.sendable.Consignment;

public interface StorageStrategy {

    /***
     * Adjusts expiration date of the consignment
     * minuses the standard expiration time by the expiration time difference
     * @param consignment consignment to adjust
     */
    void adjustExpirationDate(Consignment consignment);

    int getTemperature();
    int getHumidity();
    int getVentilation();
    StorageType getStorageType();

    int getExpirationTimeDiffer();

}

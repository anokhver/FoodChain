package cz.cvut.fel.omo.storage;

import cz.cvut.fel.omo.sendable.Consignment;

import java.util.List;

public interface StorageStrategy {

    /***
     * Removes expired consignments from storage
     * @param consignments list of consignments in storage
     */
    void trowAwayExpired(List<Consignment> consignments);
    void adjustExpirationDate(Consignment consignment);

    int getTemperature();
    int getHumidity();
    int getVentilation();

    StorageType getStorageType();

}

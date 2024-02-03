package cz.cvut.fel.omo.storage;

import cz.cvut.fel.omo.sendable.Consignment;

import java.util.List;

public interface StorageStrategy {

    /***
     * Removes one day from expiration date of all consignments in storage
     */
    void oneDayPass();

    /***
     * Removes expired consignments from storage
     * @param consignments list of consignments in storage
     */
    void trowAwayExpired(List<Consignment> consignments);

    int getTemperature();
    int getHumidity();
    int getVentilation();

    StorageType getStorageType();

}

package cz.cvut.fel.omo.storage;

import cz.cvut.fel.omo.food.Consignment;

import java.util.List;

public interface StorageStrategy {

    /***
     * Stores consignment in storage
     * @param consignments list of consignments in storage
     * @param consignment consignment to be stored
     */
    void store(List<Consignment> consignments, Consignment consignment);

    /***
     * Removes one day from expiration date of all consignments in storage
     */
    void oneDayPass();

    /***
     * Removes expired consignments from storage
     * @param consignments list of consignments in storage
     */
    void trowAwayExpired(List<Consignment> consignments);
}

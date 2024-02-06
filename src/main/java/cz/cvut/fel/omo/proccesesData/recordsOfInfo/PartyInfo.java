package cz.cvut.fel.omo.proccesesData.recordsOfInfo;

import cz.cvut.fel.omo.parties.interfaces.PartyType;
import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.storage.StorageType;

import java.util.List;

/***
 * Class that holds basic information contained in any party
 * @param consignments list of consignments currently held by the party
 * @param money amount of money the party currently has
 * @param partyType type of the party
 * @param storageType type of the storage the party uses
 * @param margin price differencing that it applies
 */
public record PartyInfo(List<Consignment> consignments, int money, PartyType partyType, StorageType storageType, int margin) {}

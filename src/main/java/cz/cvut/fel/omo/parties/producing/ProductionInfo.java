package cz.cvut.fel.omo.parties.producing;

import cz.cvut.fel.omo.sendable.ProductType;

/**
 * Class representing production information
 */
public record ProductionInfo(int productionTime, int quantity, ProductType productType, int daysToExpire) {}
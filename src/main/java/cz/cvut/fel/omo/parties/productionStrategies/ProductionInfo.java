package cz.cvut.fel.omo.parties.productionStrategies;

import cz.cvut.fel.omo.sendable.ProductType;

public record ProductionInfo(int productionTime, int quantity, ProductType productType, int daysToExpire) {}
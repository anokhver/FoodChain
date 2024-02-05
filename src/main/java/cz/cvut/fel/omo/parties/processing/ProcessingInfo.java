package cz.cvut.fel.omo.parties.processing;

import cz.cvut.fel.omo.sendable.ProductType;

public record ProcessingInfo(ProductType initialProduct, ProductType resultingProduct, int daysToExpire) {}

package cz.cvut.fel.omo.parties.processing;

import cz.cvut.fel.omo.sendable.ProductType;

/***
 * Class that holds information about processing of products
 * @param initialProduct
 * @param resultingProduct
 * @param daysToExpire
 */
public record ProcessingInfo(ProductType initialProduct, ProductType resultingProduct, int daysToExpire) {}

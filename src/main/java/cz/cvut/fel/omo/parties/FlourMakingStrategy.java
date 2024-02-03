package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.sendable.ProductType;

public class FlourMakingStrategy implements ProcessingStrategy
{
    private final double quantityRatio = 3.0;
    private final ProductType initialProductType = ProductType.Wheat;
    private final ProductType resultingProductType = ProductType.Flour;
    @Override
    public void process(Consignment initial)
    {
        if (initial.getProductType()!= initialProductType)
            return;
        int newQuantity = (int)(initial.getQuantity()/quantityRatio);
        //initial.transform(resultingProductType, newQuantity);
    }

    @Override
    public ProductType getInitialProductType()
    {
        return ProductType.Wheat;
    }

    @Override
    public ProductType getResultingProductType()
    {
        return ProductType.Flour;
    }
}

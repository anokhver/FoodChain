package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.Product;
import cz.cvut.fel.omo.food.Consignment;
import cz.cvut.fel.omo.food.ProductType;

public class FlourMakingStrategy implements ProcessingStrategy
{
    private final double quantityRatio = 3.0;
    private final ProductType initialProductType = ProductType.Wheat;
    private final ProductType resultingProductType = ProductType.Flour;
    @Override
    public void process(Consignment initial)
    {
        if (initial.getFoodType()!= initialProductType)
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

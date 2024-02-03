package cz.cvut.fel.omo.food;

import java.util.UUID;

//represents base class of money or food product
public class Product
{
    public Product(ProductType type, int quantity)
    {
        this.productType = type;
        this.quantity = quantity;
    }
    protected ProductType productType;
    public ProductType getProductType()
    {
        return productType;
    }
    public int getQuantity()
    {
        return quantity;
    }
    protected int quantity;
}

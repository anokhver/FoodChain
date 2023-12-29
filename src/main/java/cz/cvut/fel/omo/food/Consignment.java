package cz.cvut.fel.omo.food;

import cz.cvut.fel.omo.Product;
import cz.cvut.fel.omo.transactions.ChannelType;

import java.util.List;

public class Consignment extends Product
{
    public Consignment(ProductType productType, int quantity)
    {
        this.productType = productType;
        this.quantity = quantity;
    }
    public void transform(ProductType productType, int quantity)
    {
        this.productType = productType;
        this.quantity = quantity;

    }
    protected ProductType productType;
    private List<Certificate> certificates;
    public ChannelType getChannelType() { return productType.getChannelType(); }

    public ProductType getFoodType()
    {
        return productType;
    }

    public int getQuantity()
    {
        return quantity;
    }

    //TODO: represent different product maybe not like classes but enums or something
}

package cz.cvut.fel.omo.food;

import cz.cvut.fel.omo.Product;
import cz.cvut.fel.omo.proccesesData.certificates.Certificate;
import cz.cvut.fel.omo.transactions.ChannelType;

import java.util.List;

public class Consignment extends Product
{

    protected ProductType productType;
    private List<Certificate> certificates;

    public Consignment(ProductType type, int quantity)
    {
        super();
        this.productType = type;
        this.quantity = quantity;
    }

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

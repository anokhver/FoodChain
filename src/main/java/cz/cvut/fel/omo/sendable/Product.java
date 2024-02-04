package cz.cvut.fel.omo.sendable;

/***
 * Represents base class of money or food product
 */
public class Product
{
    /***
     * Constructor
     * @param type type of product (money or food)
     * @param quantity quantity of product
     */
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

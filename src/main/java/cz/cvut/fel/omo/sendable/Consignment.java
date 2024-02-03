package cz.cvut.fel.omo.sendable;

import cz.cvut.fel.omo.proccesesData.certificates.Certificate;
import cz.cvut.fel.omo.transactions.ChannelType;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

public class Consignment extends Product
{

    protected ProductType productType;
    private List<Certificate> certificates = new ArrayList<>();
    private boolean reserved = false;

    private final String id;

    public Consignment(ProductType type, int quantity)
    {
        super();
        this.productType = type;
        this.quantity = quantity;
        id = UUID.randomUUID().toString();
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
    public void addCertificate(Certificate certificate)
    {
        certificates.add(certificate);
    }

    public Consignment split(int newConsignmentQuantity)
    {
        if (newConsignmentQuantity >= quantity)
            return null;
        quantity-=newConsignmentQuantity;
        Consignment splittedConsignment = new Consignment(productType, newConsignmentQuantity);
        for (var certificate : certificates)
        {
            //TODO copy certificates
        }
        return splittedConsignment;
    }
    public void reserve()
    {
        reserved = true;
    }

    public boolean isReserved()
    {
        return reserved;
    }

    public String getId() {
        return id;
    }


    //TODO: represent different product maybe not like classes but enums or something
}

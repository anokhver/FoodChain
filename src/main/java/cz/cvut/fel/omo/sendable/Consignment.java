package cz.cvut.fel.omo.sendable;

import cz.cvut.fel.omo.proccesesData.CustomPublicKey;
import cz.cvut.fel.omo.proccesesData.certificates.Certificate;
import cz.cvut.fel.omo.transactions.ChannelType;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Consignment extends Product
{

    private List<Certificate> certificates = new ArrayList<>();
    private boolean reserved = false;
    private final String id;

    private final int creationTick;
    public Consignment(ProductType type, int quantity, int creationTick)
    {
        super(type, quantity);
        id = UUID.randomUUID().toString();
        this.creationTick = creationTick;
    }

    public ChannelType getChannelType() { return productType.getChannelType(); }

    public void addCertificate(CustomPublicKey key, Certificate certificate)
    {
        if(key != certificate.getSignature())
        {
            throw new IllegalArgumentException("Certificate signature does not match the key");
        }
        else {
            certificates.add(certificate);
        }
    }

    public Consignment split(int newConsignmentQuantity)
    {
        if (newConsignmentQuantity >= quantity)
            return null;
        quantity-=newConsignmentQuantity;
        Consignment splittedConsignment = new Consignment(productType, newConsignmentQuantity, creationTick);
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
    public int getCreationTick() {
        return creationTick;
    }

    //TODO: represent different product maybe not like classes but enums or something
}

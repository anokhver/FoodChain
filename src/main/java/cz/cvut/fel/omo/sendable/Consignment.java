package cz.cvut.fel.omo.sendable;

import cz.cvut.fel.omo.parties.interfaces.PartyType;
import cz.cvut.fel.omo.proccesesData.CustomPublicKey;
import cz.cvut.fel.omo.proccesesData.certificates.Certificate;
import cz.cvut.fel.omo.proccesesData.certificates.ConsigmentInfo;
import cz.cvut.fel.omo.transactions.ChannelType;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Consignment extends Product
{

    private final List<Certificate> certificates = new ArrayList<>();
    private boolean reserved = false;
    private final String id;
    private final int creationTick;

    public Consignment(ProductType type, int quantity, int creationTick)
    {
        super(type, quantity);
        id = UUID.randomUUID().toString();
        this.creationTick = creationTick;
    }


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
            splittedConsignment.addCertificate(certificate.getSignature(), certificate);
        }

        return splittedConsignment;
    }

    public ConsigmentInfo generateConsignmentInfo()
    {
        ///TODO: expiration date
        return new ConsigmentInfo(id, creationTick, creationTick, productType, quantity);
    }

    public Certificate getSpecificCertificate(PartyType partyType) {
        return certificates.stream().filter(certificateRegular -> certificateRegular.getPartyType() == partyType).findFirst().orElse(null);
    }

    public void printSpecificCertificate(PartyType partyType) {
        Certificate certificates = getSpecificCertificate(partyType);
        if (certificates != null) {
            certificates.printCertificate(System.out);
        }
    }

    public void printAllCertificates(PrintStream printStream) {
        for (Certificate certificates : certificates) {
            certificates.printCertificate(printStream);
        }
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

    public List<Certificate> getCertificates() {
        return certificates;
    }


    public ChannelType getChannelType() { return productType.getChannelType(); }


    //TODO: represent different product maybe not like classes but enums or something
}

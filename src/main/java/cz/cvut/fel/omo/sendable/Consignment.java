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

    /**
     * The day it was created
     */
    private final int creationTick;

    /**
     * How many days it can be stored
     */
    private int daysToExpire;

    public int getDaysToExpire()
    {
        return daysToExpire;
    }

    public Consignment(ProductType type, int quantity, int creationTick, int daysToExpire)
    {
        super(type, quantity);
        id = UUID.randomUUID().toString();
        this.creationTick = creationTick;
        this.daysToExpire = daysToExpire;
    }


    /***
     * Adds a certificate to the consignment
     * @param key the key that signed the certificate
     * @param certificate the certificate to be added
     */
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

    /***
     * Splits the consignment into two consignments
     * @param newConsignmentQuantity the quantity of the new consignment
     * @return the new consignment that will be sent to the other party
     */
    public Consignment split(int newConsignmentQuantity)
    {
        if (newConsignmentQuantity >= quantity)
            return null;
        quantity-=newConsignmentQuantity;
        Consignment splittedConsignment = new Consignment(productType, newConsignmentQuantity, creationTick, daysToExpire);
        for (var certificate : certificates)
        {
            splittedConsignment.addCertificate(certificate.getSignature(), certificate);
        }

        return splittedConsignment;
    }

    /***
     * Generates a consignment info object
     * @return the consignment info object
     */
    public ConsigmentInfo generateConsignmentInfo()
    {
        ///TODO: expiration date
        return new ConsigmentInfo(id, creationTick, creationTick, productType, quantity);
    }


    //TODO the difference beetwen regualr certificate and split certificate

    /***
     * Gets a specific certificate
     * @param partyType the type of the party that
     * @return the certificate
     */
    public Certificate getSpecificCertificate(PartyType partyType) {
        return certificates.stream().filter(certificateRegular -> certificateRegular.getPartyType() == partyType).findFirst().orElse(null);
    }

    /***
     * Prints a specific certificate given by some party
     * @param partyType the type of the party
     */
    public void printSpecificCertificate(PartyType partyType) {
        Certificate certificates = getSpecificCertificate(partyType);
        if (certificates != null) {
            certificates.printCertificate(System.out);
        }
    }

    /***
     * Prints all certificates
     * @param printStream the stream to print to
     */
    public void printAllCertificates(PrintStream printStream) {
        for (Certificate certificates : certificates) {
            certificates.printCertificate(printStream);
        }
    }

    /***
     * Changes the expiration date of the consignment
     * minuses the difference from the expiration date
     * @param difference the difference in days
     */
    public void changeExpirationDate(int difference)
    {
        daysToExpire -= difference;
    }

    /***
     * Reserves the consignment
     *
     */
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

    public static Consignment copyConsignment(Consignment original)
    {
        Consignment result = new Consignment(original.productType, original.quantity, original.creationTick, original.daysToExpire);
        for (var certificate : original.certificates)
        {
             result.addCertificate(certificate.getSignature(), certificate);
        }

        return result;
    }


    //TODO: represent different product maybe not like classes but enums or something
}

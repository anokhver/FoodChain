package cz.cvut.fel.omo.sendable;

import cz.cvut.fel.omo.parties.interfaces.PartyType;
import cz.cvut.fel.omo.statisticData.CustomPublicKey;
import cz.cvut.fel.omo.statisticData.certificates.Certificate;
import cz.cvut.fel.omo.statisticData.recordsOfInfo.ConsignmentInfo;
import cz.cvut.fel.omo.transactions.recordsEnums.ChannelType;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/***
 * Class representing a package of consignment
 */
public class Consignment extends Product
{

    private final List<Certificate> certificates = new ArrayList<>(); // list of certificates that it has
    private boolean reserved = false; // if it is reserved for the transaction
    private final String id; // unique id of the consignment
    private final int creationTick; // the tick when it was created
    private int daysToExpire; // the ticks till expireation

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
    public ConsignmentInfo generateConsignmentInfo()
    {
        return new ConsignmentInfo(id, creationTick, daysToExpire, productType, quantity);
    }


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
     */
    public void printSpecificCertificate(PartyType partyType) throws IOException
    {
        FileWriter out = new FileWriter("SpecificCertificate_" + partyType + "_" + id + ".txt");
        Certificate certificates = getSpecificCertificate(partyType);
        if (certificates != null) {
            certificates.printCertificate(out);
        }
        else
        {
            out.write("No certificate found");
        }
        out.close();
    }

    /***
     * Prints all certificates
     */
    public void printAllCertificates() throws IOException
    {
        FileWriter out = new FileWriter("AllCertificates_" + id + ".txt");
        out.write("Consignment ID: " + id + "\n");
        out.write("Consignment type: " + getProductType() + "\n");

        for (Certificate certificates : certificates) {
            certificates.printCertificate(out);
        }
        out.close();
    }

    /***
     * Changes the expiration date of the consignment
     * minuses the difference from the expiration date
     * @param difference the difference in days
     */
    public void changeExpirationDate(int difference)
    {
        this.daysToExpire -= difference;
    }

    /***
     * Reserves the consignment for the transaction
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

    public int getDaysToExpire()
    {
        return daysToExpire;
    }

    public static Consignment copyConsignment(Consignment original)
    {
        Consignment result = new Consignment(original.productType, original.quantity, original.creationTick, original.daysToExpire);
        for (var certificate : original.certificates)
        {
             result.addCertificate(certificate.getSignature(), certificate);
        }

        return result;
    }
}

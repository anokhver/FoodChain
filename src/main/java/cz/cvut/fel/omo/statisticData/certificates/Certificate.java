package cz.cvut.fel.omo.statisticData.certificates;

import cz.cvut.fel.omo.parties.interfaces.PartyType;
import cz.cvut.fel.omo.statisticData.Signable;

import java.io.FileWriter;
import java.io.IOException;
import java.util.UUID;


/***
 * Abstract class for all certificates
 * All the certificates have common attributes and methods
 */
public abstract class Certificate extends Signable
{

    protected final String certificateId; // unique identifier of the certificate
    protected final String issuerId; // unique identifier of the issuer
    protected final PartyType partyType; // type of the party that the certificate is issued by

    /***
     * Constructor for the certificate
     * @param issuerId unique identifier of the issuer
     * @param partyType type of the party that the certificate is issued by
     */
    public Certificate(String issuerId, PartyType partyType) {
        super();
        this.certificateId = UUID.randomUUID().toString();
        this.issuerId = issuerId;
        this.partyType = partyType;
    }

    /***
     * Prints the basic information of the certificate that is common to all certificates
     * @param output the file to write to
     */
    protected void printBasicCertificateInfo(FileWriter output) throws IOException
    {
        output.write(String.format("| Certificate ID:    %s%n", certificateId));
        output.write(String.format("| Issuer ID:         %s%n", issuerId));
        output.write(String.format("| Party Type:        %s%n", partyType.toString()));
        output.write(String.format("| Signature:         %s%n", getSignature().toString()));
        output.write(String.format("| TimestampCreation:         %s%n", getTimestampCreation()));
        output.write(String.format("| TimestampSignature:         %s%n", getTimestampSignature()));
    }

    /***
     * Prints all info for each specific certificate
     * @param output the file to write to
     */
    public abstract void printCertificate(FileWriter output) throws IOException;

    public String getIssuerId() {
        return issuerId;
    }

    public PartyType getPartyType() {
        return partyType;
    }


}
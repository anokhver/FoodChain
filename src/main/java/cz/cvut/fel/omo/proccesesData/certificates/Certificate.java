package cz.cvut.fel.omo.proccesesData.certificates;

import cz.cvut.fel.omo.parties.interfaces.PartyType;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.proccesesData.Signable;

import java.io.PrintStream;
import java.util.Date;
import java.util.UUID;

public class Certificate extends Signable {

    //TODO signature
    //TODO
    private final String certificateId;
    private final String issuerId;
    private final String productId;

    private final Date expirationDate;    //Expiration date of the product
    private final Date creationDate;    //Creation date of the product

    private final ProductType productType;
    private final PartyType partyType;
    private final StorageInfo storageInfo;

    public Certificate(String issuerId, String productId,
                       Date creationDate, Date expirationDate,
                       ProductType productType, PartyType partyType,
                       StorageInfo storageInfo) {
        super();
        this.partyType = partyType;
        this.storageInfo = storageInfo;
        this.certificateId =  UUID.randomUUID().toString();
        this.issuerId = issuerId;
        this.productId = productId;
        this.creationDate = creationDate;
        this.expirationDate = expirationDate;
        this.productType = productType;
    } //Made this constructor just to fix errors


    public void printCertificate(PrintStream output) {

        output.printf("========================================%n");
        output.printf("| Certificate ID:    %s%n", certificateId);
        output.printf("| Issuer ID:         %s%n", issuerId);
        output.printf("| Party Type:        %s%n", partyType.toString());
        output.printf("----------------------------------------%n");
        output.printf("| Product ID:        %s%n", productId);
        output.printf("| Product Type:      %s%n", productType.toString());
        output.printf("| Creation Date:     %s%n", creationDate);
        output.printf("| Expiration Date:   %s%n", expirationDate);
        output.printf("----------------------------------------%n");
        output.printf("| Storage Info:%n");
        storageInfo.printStorageInfo(output);
        output.printf("----------------------------------------%n");
        output.printf("| Signature:         %s%n", getSignature().toString());
        output.printf("| Timestamp:         %s%n", getTimestamp());
        output.printf("========================================%n");

    }


}

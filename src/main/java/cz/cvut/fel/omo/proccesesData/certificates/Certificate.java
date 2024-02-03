package cz.cvut.fel.omo.proccesesData.certificates;

import cz.cvut.fel.omo.parties.interfaces.PartyType;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.proccesesData.Singable;

import java.io.PrintStream;
import java.util.UUID;

public class Certificate extends Singable {

    private final String certificateId;
    private final String issuerId;
    private final PartyType partyType;
    private final StorageInfo storageInfo;
    private final ProductInfo productInfo;
    public Certificate(String issuerId, String productId,
                       int creationDate, int expirationDate,
                       ProductType productType, PartyType partyType,
                       StorageInfo storageInfo) {
        super();
        this.partyType = partyType;
        this.storageInfo = storageInfo;
        this.certificateId =  UUID.randomUUID().toString();
        this.issuerId = issuerId;
        this.productInfo = new ProductInfo(productId, creationDate, expirationDate, productType);
    }


    public void printCertificate(PrintStream output) {

        output.printf("========================================%n");
        output.printf("| Certificate ID:    %s%n", certificateId);
        output.printf("| Issuer ID:         %s%n", issuerId);
        output.printf("| Party Type:        %s%n", partyType.toString());
        output.printf("----------------------------------------%n");
        output.printf("| Product Info:%n");
        productInfo.printPrintInfo(output);
        output.printf("----------------------------------------%n");
        output.printf("| Storage Info:%n");
        storageInfo.printStorageInfo(output);
        output.printf("----------------------------------------%n");
        output.printf("| Signature:         %s%n", getSignature().toString());
        output.printf("| TimestampCreation:         %s%n", getTimestampCreation().toString());
        output.printf("| TimestampSignature:         %s%n", getTimestampSignature().toString());
        output.printf("========================================%n");

    }

    public String getIssuerId() {
        return issuerId;
    }
}

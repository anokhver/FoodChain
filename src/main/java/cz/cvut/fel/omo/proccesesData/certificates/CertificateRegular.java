package cz.cvut.fel.omo.proccesesData.certificates;

import cz.cvut.fel.omo.parties.interfaces.PartyType;
import cz.cvut.fel.omo.sendable.ProductType;

import java.io.PrintStream;

public class CertificateRegular extends Certificate {

    private final StorageInfo storageInfo;
    private final ProductInfo productInfo;

    public CertificateRegular(String issuerId, String productId,
                              int creationDate, int expirationDate,
                              ProductType productType, PartyType partyType,
                              StorageInfo storageInfo, int productQuantity) {
        super(creationDate, issuerId, partyType);
        this.storageInfo = storageInfo;
        this.productInfo = new ProductInfo(productId, creationDate, expirationDate, productType, productQuantity);
    }



    public void printCertificate(PrintStream output) {

        output.printf("========================================%n");
        output.printf("| Certificate ID:    %s%n", certificateId);
        output.printf("| Issuer ID:         %s%n", issuerId);
        output.printf("| Party Type:        %s%n", partyType.toString());
        output.printf("----------------------------------------%n");
        output.printf("| Product Info:%n");
        productInfo.printProductInfo(output);
        output.printf("----------------------------------------%n");
        output.printf("| Storage Info:%n");
        storageInfo.printStorageInfo(output);
        output.printf("----------------------------------------%n");
        output.printf("| Signature:         %s%n", getSignature().toString());
        output.printf("| TimestampCreation:         %s%n", getTimestampCreation());
        output.printf("| TimestampSignature:         %s%n", getTimestampSignature());
        output.printf("========================================%n");

    }

    public StorageInfo getStorageInfo() {
        return storageInfo;
    }

    public ProductInfo getProductInfo() {
        return productInfo;
    }

}

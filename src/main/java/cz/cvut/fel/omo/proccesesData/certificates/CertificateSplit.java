package cz.cvut.fel.omo.proccesesData.certificates;

import cz.cvut.fel.omo.parties.interfaces.PartyType;

import java.io.PrintStream;

public class CertificateSplit extends Certificate{

    private final ProductInfo originalProductInfo;
    private final ProductInfo newProductInfo_parent;
    private final ProductInfo newProductInfo_child;

    public CertificateSplit(int timestampCreation, String issuerId, PartyType partyType, ProductInfo originalProductInfo, ProductInfo newProductInfo_parent, ProductInfo newProductInfo_child) {
        super(timestampCreation, issuerId, partyType);
        this.newProductInfo_child = newProductInfo_child;
        this.newProductInfo_parent = newProductInfo_parent;
        this.originalProductInfo = originalProductInfo;
    }

    @Override
    public void printCertificate(PrintStream output) {
        output.printf("========================================%n");
        output.printf("| Certificate ID:    %s%n", certificateId);
        output.printf("| Issuer ID:         %s%n", issuerId);
        output.printf("| Party Type:        %s%n", partyType.toString());
        output.printf("----------------------------------------%n");
        output.printf("| Original consignment Info:%n");
        originalProductInfo.printProductInfo(output);
        output.printf("----------------------------------------%n");
        output.printf("| New consignment Info  current:%n");
        newProductInfo_child.printProductInfo(output);
        output.printf("| New consignment Info  left behind:%n");
        newProductInfo_parent.printProductInfo(output);
        output.printf("----------------------------------------%n");
        output.printf("| Signature:         %s%n", getSignature().toString());
        output.printf("| TimestampCreation:         %s%n", getTimestampCreation());
        output.printf("| TimestampSignature:         %s%n", getTimestampSignature());
        output.printf("========================================%n");
    }


}

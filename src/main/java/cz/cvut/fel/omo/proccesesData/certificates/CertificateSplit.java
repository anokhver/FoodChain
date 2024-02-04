package cz.cvut.fel.omo.proccesesData.certificates;

import cz.cvut.fel.omo.parties.interfaces.PartyType;

import java.io.PrintStream;

public class CertificateSplit extends Certificate{

    private final ConsigmentInfo originalConsigmentInfo;
    private final ConsigmentInfo newConsigmentInfo_parent;
    private final ConsigmentInfo newConsigmentInfo_child;

    public CertificateSplit(int timestampCreation, String issuerId, PartyType partyType, ConsigmentInfo originalConsigmentInfo, ConsigmentInfo newConsigmentInfo_parent, ConsigmentInfo newConsigmentInfo_child) {
        super(timestampCreation, issuerId, partyType);
        this.newConsigmentInfo_child = newConsigmentInfo_child;
        this.newConsigmentInfo_parent = newConsigmentInfo_parent;
        this.originalConsigmentInfo = originalConsigmentInfo;
    }

    @Override
    public void printCertificate(PrintStream output) {
        output.printf("========================================%n");
        output.printf("| Certificate ID:    %s%n", certificateId);
        output.printf("| Issuer ID:         %s%n", issuerId);
        output.printf("| Party Type:        %s%n", partyType.toString());
        output.printf("----------------------------------------%n");
        output.printf("| Original consignment Info:%n");
        originalConsigmentInfo.printProductInfo(output);
        output.printf("----------------------------------------%n");
        output.printf("| New consignment Info  current:%n");
        newConsigmentInfo_child.printProductInfo(output);
        output.printf("----------------------------------------%n");
        output.printf("| New consignment Info  left behind:%n");
        newConsigmentInfo_parent.printProductInfo(output);
        output.printf("----------------------------------------%n");
        output.printf("| Signature:         %s%n", getSignature().toString());
        output.printf("| TimestampCreation:         %s%n", getTimestampCreation());
        output.printf("| TimestampSignature:         %s%n", getTimestampSignature());
        output.printf("========================================%n");
    }


}

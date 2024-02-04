package cz.cvut.fel.omo.proccesesData.certificates;

import cz.cvut.fel.omo.parties.interfaces.PartyType;
import cz.cvut.fel.omo.time.TimeManager;

import java.io.PrintStream;

public class CertificateRegular extends Certificate {

    private final StorageInfo storageInfo;
    private final ConsigmentInfo consigmentInfo;

    public CertificateRegular(String issuerId,
                              PartyType partyType,
                              StorageInfo storageInfo, ConsigmentInfo consigmentInfo){
        super(TimeManager.getInstance().getCurrentTime(), issuerId, partyType);
        this.storageInfo = storageInfo;
        this.consigmentInfo = consigmentInfo;
    }



    public void printCertificate(PrintStream output) {

        output.printf("========================================%n");
        output.printf("| Certificate ID:    %s%n", certificateId);
        output.printf("| Issuer ID:         %s%n", issuerId);
        output.printf("| Party Type:        %s%n", partyType.toString());
        output.printf("----------------------------------------%n");
        output.printf("| Product Info:%n");
        consigmentInfo.printProductInfo(output);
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

    public ConsigmentInfo getProductInfo() {
        return consigmentInfo;
    }

}

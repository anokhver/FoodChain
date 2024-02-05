package cz.cvut.fel.omo.proccesesData.certificates;

import cz.cvut.fel.omo.parties.interfaces.PartyType;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;


/***
 * Certificate created after just accepting consignment
 * to ints storage
 */
public class CertificateRegular extends Certificate {

    private final StorageInfo storageInfo;
    private final ConsignmentInfo consignmentInfo;

    private final int appliedMargin;
    public CertificateRegular(String issuerId,
                              PartyType partyType,
                              StorageInfo storageInfo, ConsignmentInfo consignmentInfo
    , int appliedMargin){
        super(issuerId, partyType);
        this.storageInfo = storageInfo;
        this.consignmentInfo = consignmentInfo;
        this.appliedMargin = appliedMargin;
    }



    public void printCertificate(FileWriter output) throws IOException
    {
        output.write("=============Regular certificate========\n");
        printBasicCertificateInfo(output);
        output.write("----------------------------------------\n");
        output.write(String.format("| Applied Margin:    %d%n", appliedMargin));
        output.write("----------------------------------------\n");
        output.write("| Consignment Info:\n");
        consignmentInfo.printProductInfo(output);
        output.write("----------------------------------------\n");
        output.write("| Storage Info:\n");
        storageInfo.printStorageInfo(output);
        output.write("========================================\n");
    }

    public StorageInfo getStorageInfo() {
        return storageInfo;
    }

    public ConsignmentInfo getProductInfo() {
        return consignmentInfo;
    }

}

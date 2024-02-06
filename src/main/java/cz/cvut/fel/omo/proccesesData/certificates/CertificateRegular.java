package cz.cvut.fel.omo.proccesesData.certificates;

import cz.cvut.fel.omo.parties.interfaces.PartyType;
import cz.cvut.fel.omo.proccesesData.recordsOfInfo.ConsignmentInfo;
import cz.cvut.fel.omo.proccesesData.recordsOfInfo.StorageInfo;

import java.io.FileWriter;
import java.io.IOException;


/***
 * Certificate created after just accepting consignment
 * to ints storage
 */
public class CertificateRegular extends Certificate {

    private final StorageInfo storageInfo; //info about the storage
    private final ConsignmentInfo consignmentInfo; //info about the consignment

    private final int appliedMargin; //margin applied to the consignment

    /**
     * Constructor for the certificate
     * @param issuerId id of the issuer
     * @param partyType type of the issuer
     * @param storageInfo info about the storage
     * @param consignmentInfo info about the consignment
     * @param appliedMargin margin applied to the consignment
     */
    public CertificateRegular(String issuerId,
                              PartyType partyType,
                              StorageInfo storageInfo, ConsignmentInfo consignmentInfo
    , int appliedMargin){
        super(issuerId, partyType);
        this.storageInfo = storageInfo;
        this.consignmentInfo = consignmentInfo;
        this.appliedMargin = appliedMargin;
    }


    @Override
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

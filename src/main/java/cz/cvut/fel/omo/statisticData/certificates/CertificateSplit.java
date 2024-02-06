package cz.cvut.fel.omo.statisticData.certificates;

import cz.cvut.fel.omo.parties.interfaces.PartyType;
import cz.cvut.fel.omo.statisticData.recordsOfInfo.ConsignmentInfo;

import java.io.FileWriter;
import java.io.IOException;

/**
 * Certificate for split of consignment
 * Is generated to indicate that the package was split in two parts
 */
public class CertificateSplit extends Certificate{

    private final ConsignmentInfo originalConsignmentInfo;  //info about the original consignment
    private final ConsignmentInfo newConsignmentInfo_parent; //info about the consignment that was left behind
    private final ConsignmentInfo newConsignmentInfo_child; //info about the consignment that was taken


    /**
     * Constructor for the certificate
     * @param issuerId id of the issuer
     * @param partyType type of the issuer
     * @param originalConsignmentInfo info about the original consignment
     * @param newConsignmentInfo_parent info about the consignment that was left behind
     * @param newConsignmentInfo_child info about the consignment that was taken
     */
    public CertificateSplit(String issuerId,
                            PartyType partyType, ConsignmentInfo originalConsignmentInfo,
                            ConsignmentInfo newConsignmentInfo_parent, ConsignmentInfo newConsignmentInfo_child) {
        super(issuerId, partyType);
        this.newConsignmentInfo_child = newConsignmentInfo_child;
        this.newConsignmentInfo_parent = newConsignmentInfo_parent;
        this.originalConsignmentInfo = originalConsignmentInfo;
    }

    @Override
    public void printCertificate(FileWriter output) throws IOException
    {
        output.write("=============Split certificate==========\n");
        printBasicCertificateInfo(output);
        output.write("----------------------------------------\n");
        output.write("| Original consignment Info:\n");
        originalConsignmentInfo.printProductInfo( output);
        output.write("----------------------------------------\n");
        output.write(String.format("| New consignment Info  current:%n"));
        newConsignmentInfo_child.printProductInfo(output);
        output.write("----------------------------------------\n");
        output.write("| New consignment Info  left behind:\n");
        newConsignmentInfo_parent.printProductInfo(output);
        output.write("========================================\n");
    }


    public ConsignmentInfo getOriginalConsigmentInfo()
    {
        return originalConsignmentInfo;
    }

    public ConsignmentInfo getNewConsigmentInfo_parent()
    {
        return newConsignmentInfo_parent;
    }

    public ConsignmentInfo getNewConsigmentInfo_child()
    {
        return newConsignmentInfo_child;
    }

}

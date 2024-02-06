package cz.cvut.fel.omo.statisticData.certificates;

import cz.cvut.fel.omo.parties.interfaces.PartyType;
import cz.cvut.fel.omo.statisticData.recordsOfInfo.ConsignmentInfo;

import java.io.FileWriter;
import java.io.IOException;

/**
 * Certificate for processing consignment
 * Is only created by the processors
 * Contains information about the previous consignment and the newly made consignment
 */
public class CertificateProccesing extends Certificate
{
    private final ConsignmentInfo previousConsignmentInfo; //info about the consignment before processing
    private final ConsignmentInfo proccessedConsignmentInfo; //info about the consignment after processing

    private final Integer timeToProcess; //time it took to process the consignment


    /**
     * Constructor for the certificate
     * @param timeToProcess time it took to process the consignment
     * @param issuerId id of the issuer
     * @param previousConsignmentInfo info about the consignment before processing
     * @param proccessedConsignmentInfo info about the consignment after processing
     */
    public CertificateProccesing(Integer timeToProcess, String issuerId,
                                 ConsignmentInfo previousConsignmentInfo,
                                 ConsignmentInfo proccessedConsignmentInfo)
    {
        super(issuerId, PartyType.enPRODUCER);
        this.timeToProcess = timeToProcess;
        this.previousConsignmentInfo = previousConsignmentInfo;
        this.proccessedConsignmentInfo = proccessedConsignmentInfo;
    }

    @Override
    public void printCertificate(FileWriter output) throws IOException
    {
        output.write("========Processing certificate==========\n");
        printBasicCertificateInfo(output);
        output.write("----------------------------------------\n");
        output.write("| Previous consignment Info:\n");
        previousConsignmentInfo.printProductInfo(output);
        output.write("----------------------------------------\n");
        output.write("| Processed consignment Info:\n");
        proccessedConsignmentInfo.printProductInfo(output);
        output.write(String.format("Time to process: %d%n", timeToProcess));
        output.write("========================================\n");
    }

    public ConsignmentInfo getPreviousConsigmentInfo()
    {
        return previousConsignmentInfo;
    }

    public ConsignmentInfo getProccessedConsigmentInfo()
    {
        return proccessedConsignmentInfo;
    }

    public Integer getTimeToProcess() { return timeToProcess; }

}

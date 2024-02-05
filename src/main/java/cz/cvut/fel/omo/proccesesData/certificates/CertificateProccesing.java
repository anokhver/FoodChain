package cz.cvut.fel.omo.proccesesData.certificates;

import cz.cvut.fel.omo.parties.interfaces.PartyType;

import java.io.FileWriter;
import java.io.IOException;

public class CertificateProccesing extends Certificate
{
    private final ConsignmentInfo previousConsignmentInfo;
    private final ConsignmentInfo proccessedConsignmentInfo;

    private final Integer timeToProcess;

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

    public Integer getTimeToProcess()
    {
        return timeToProcess;
    }


}

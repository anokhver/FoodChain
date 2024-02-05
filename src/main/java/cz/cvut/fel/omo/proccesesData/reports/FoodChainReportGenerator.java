package cz.cvut.fel.omo.proccesesData.reports;

import cz.cvut.fel.omo.SingletonLogger;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.proccesesData.certificates.CertificateProccesing;
import cz.cvut.fel.omo.proccesesData.certificates.CertificateRegular;
import cz.cvut.fel.omo.proccesesData.certificates.CertificateSplit;
import cz.cvut.fel.omo.sendable.Consignment;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

/***
 * Generates report for consignment
 * describing what happen to it during simulation
 */
public class FoodChainReportGenerator implements ReportGenerator
{
    private final List<Party> parties;
    private String filepath = "reports/FoodChainReport";

    //TODO delete
    private final List<Integer> timeSpendParty = new ArrayList<>();

    public FoodChainReportGenerator(List<Party> parties)
    {
        this.parties = parties;
    }

    @Override
    public void generateReport()
    {
    }


    //TODO: implement
    private void calculateTimeSpend(Consignment consignment)
    {
        int previousTime = 0;
        for(var certificate : consignment.getCertificates())
        {
            if(certificate instanceof CertificateRegular)
            {
                int currentTime = certificate.getTimestampCreation();
                int timeSpent = currentTime - previousTime;
                timeSpendParty.add(timeSpent);
                previousTime = currentTime;
            }
        }
    }


    public void generateReportFromId(String id)
    {
        SingletonLogger.getInstance().log(Level.INFO, "Generating FoodChain report for consignment with id: " + id);
        Consignment consignment = null;
        for(var party : parties)
        {
            consignment = party.getStorage().getAllConsignments().stream().filter(c -> c.getId().equals(id)).findFirst().orElse(null);
            if(consignment != null)
            {
                break;
            }
        }
        if(consignment == null)
        {
            SingletonLogger.getInstance().log(Level.INFO, "Consignment not found");
            return;
        }
        generateReportFromConsignment(consignment);
    }

    /***
     * Generates report for consignment
     * describing what process was done but what party
     * and when
     * @param consignment consignment to generate report for
     */
    public void generateReportFromConsignment(Consignment consignment)
    {

        //steps that consignment went through counting from 0
        int stepsCount = 0;
        //creating file with id of consignment
        filepath += consignment.getProductType().toString() + " " + consignment.getId() + ".txt";

        try (FileWriter writer = new FileWriter(filepath))
        {
            writer.write(String.format("Food chain report for: %s\n", consignment.getId()));
            writer.write("Product type:     " + consignment.getProductType() + "\n");

            //goes through all certificates and takes needed data for report
            for(var certificate : consignment.getCertificates())
            {
                writer.write("              Step " + stepsCount + " at time " + certificate.getTimestampCreation() + "\n");
                if(certificate instanceof CertificateSplit splitCertificate) {
                    generateForSplitter(splitCertificate, writer);
                    writer.write(" After splitting was again stored with new certificate\n");
                } else if(certificate instanceof CertificateRegular regularCertificate) {
                    switch (regularCertificate.getPartyType()) {
                        case enPRODUCER -> genForProducerReg(regularCertificate, writer);
                        case enCONSUMER -> genForConsumerReg(regularCertificate, writer);
                        case enPROCESSOR -> genForProcessorReg(regularCertificate, writer);
                        case enSELLER -> genForSellerReg(regularCertificate, writer);
                    }
                }
                else if(certificate instanceof CertificateProccesing processingCertificate)
                {
                    genForProcessorProc(processingCertificate, writer);
                }

            }

        }
        catch (IOException e)
        {
            e.printStackTrace();
        }


    }

    private void genForProducerReg(CertificateRegular certificate, FileWriter writer) throws IOException
    {
        writer.write("=====================================\n");
        writer.write("|-------Was stored by Producer-------\n");
        writer.write("|By:   " + certificate.getIssuerId() +  "\n");
        writer.write("=====================================\n");
    }

    private void genForProcessorReg(CertificateRegular certificate, FileWriter writer) throws IOException
    {
        writer.write("=====================================\n");
        writer.write("|-------Was received by Processor-------\n");
        writer.write("|By:   " + certificate.getIssuerId() +  "\n");
        writer.write("=====================================\n");
    }

    private void genForSellerReg(CertificateRegular certificate, FileWriter writer) throws IOException
    {
        writer.write("=====================================\n");
        writer.write("|-------Was received to Seller-------" + "\n");
        writer.write("|By:   " + certificate.getIssuerId() +  "\n");
        writer.write("=====================================\n");

    }

    private void genForConsumerReg(CertificateRegular certificate, FileWriter writer) throws IOException
    {
        writer.write("=====================================\n");
        writer.write("|-------Was received by Consumer-------" + "\n");
        writer.write("|By:   " + certificate.getIssuerId() +  "\n");
        writer.write("=====================================\n");

    }

    private void genForProcessorProc(CertificateProccesing certificate, FileWriter writer) throws IOException
    {
        writer.write("=====================================\n");
        writer.write("|-------Was processed by Processor-------\n");
        writer.write("|By:   " + certificate.getIssuerId() +  "\n");
        writer.write("|Into: " + certificate.getProccessedConsigmentInfo().productType() + "\n");
        writer.write("|From: " + certificate.getPreviousConsigmentInfo().productType() + "\n");
        writer.write("|-------Attention original product had id: " + certificate.getPreviousConsigmentInfo().productId() + "\n");
        writer.write("=====================================\n");

    }

    private void generateForSplitter(CertificateSplit certificate, FileWriter writer) throws IOException
    {
        writer.write("=====================================\n");
        writer.write("|-------The product was split-------" + "\n");
        writer.write("|By:        " + certificate.getPartyType().toString() + " " + certificate.getIssuerId() +  "\n");
        writer.write("|From old: \n");
        certificate.getNewConsigmentInfo_parent().printBasicProductInfo(writer);
        writer.write("|I    nto new: \n");
        certificate.getNewConsigmentInfo_child().printBasicProductInfo(writer);
        writer.write("|-------Attention new product got new id: " + certificate.getNewConsigmentInfo_child().productId() + " !!! \n");
        writer.write("=====================================\n");
    }



}

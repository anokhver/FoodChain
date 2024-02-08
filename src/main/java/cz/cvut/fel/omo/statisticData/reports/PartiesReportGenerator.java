package cz.cvut.fel.omo.statisticData.reports;

import cz.cvut.fel.omo.SingletonLogger;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.processing.Processor;
import cz.cvut.fel.omo.parties.producing.Producer;
import cz.cvut.fel.omo.statisticData.recordsOfInfo.StorageInfo;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/***
 * Generates report for all parties
 */
public class PartiesReportGenerator implements ReportGenerator
{

    private final List<Party> parties;
    private final String filepath = "reports/PartyReport.txt";

    private final Logger logger = SingletonLogger.getInstance();
    public PartiesReportGenerator(List<Party> parties)
    {
        this.parties = parties;
    }

    @Override
    public void generateReport()
    {
        try (FileWriter writer = new FileWriter(filepath)) {
            for (Party party : parties) {
                writer.write("=====================================\n");
                writer.write("|Party Type   : " + party.getPartyType().toString() + "\n");
                writer.write("|Party ID     : " + party.getId() + "\n");
                writer.write("--------------------------------------\n");
                writer.write("|Money                                 : " + party.getMoney() + "\n");
                writer.write("|Now is stored packages of consignments:" +  party.getStorage().getAllConsignments().size() + "\n");
                writer.write("|Storage of a party info               : \n");
                StorageInfo storageInfo = party.getStorage().generateStorageInfo();
                storageInfo.printStorageInfo(writer);
                switch (party.getPartyType())
                {
                    case enPRODUCER -> generateProducer(writer, (Producer) party);
                    case enPROCESSOR -> generateProcessor(writer, (Processor) party);
                }

                writer.write("=====================================\n");
                writer.flush(); // Manually flush the buffer

            }
        } catch (IOException e) {
            logger.log(Level.WARNING, "Failed to generate party report", e);
        }
    }

    private void generateProducer(FileWriter writer, Producer producer) throws IOException
    {

        writer.write("--------------------------------------\n");
        writer.write("|Producer makes   :" + producer.getProducedProductType().toString()  + "\n");
        writer.write("|In quantity of   :" + producer.getProductionInfo().quantity() + " \n");
        writer.write("|Production time  :" + producer.getProductionInfo().productionTime() + " \n");
        writer.write("=====================================\n");
    }

    private void generateProcessor(FileWriter writer, Processor processor) throws IOException
    {
        writer.write("--------------------------------------\n");
        writer.write("|Processor makes  :" + processor.getProcessingInfo().resultingProduct().toString()+ " from " + processor.getProcessingInfo().initialProduct().toString() + "\n");
        writer.write("|One process takes:" + processor.getProcessingDuration() + " \n");
        writer.write("=====================================\n");
    }

}

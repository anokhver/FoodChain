package cz.cvut.fel.omo.statisticData.reports;

import cz.cvut.fel.omo.parties.Consumer;
import cz.cvut.fel.omo.parties.Seller;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.processing.Processor;
import cz.cvut.fel.omo.parties.producing.Producer;
import cz.cvut.fel.omo.statisticData.recordsOfInfo.StorageInfo;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

/***
 * Generates report for all parties
 */
public class PartiesReportGenerator implements ReportGenerator
{

    private final List<Party> parties;
    private final String filepath = "reports/PartyReport.txt";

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
                    case enCONSUMER -> generateConsumer(writer, (Consumer) party);
                    case enSELLER -> generateSeller(writer, (Seller) party);
                    case enPROCESSOR -> generateProcessor(writer, (Processor) party);
                }

                writer.write("=====================================\n");
                writer.flush(); // Manually flush the buffer

            }
        } catch (IOException e) {
            e.printStackTrace();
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

    private void generateConsumer(FileWriter writer, Consumer consumer) throws IOException
    {
        //if will be needed
    }

    private void generateSeller(FileWriter writer, Seller seller) throws IOException
    {
        //if will be needed
    }

    private void generateProcessor(FileWriter writer, Processor processor) throws IOException
    {
        writer.write("--------------------------------------\n");
        writer.write("|Processor makes  :" + processor.getProcessingInfo().resultingProduct().toString()+ " from " + processor.getProcessingInfo().initialProduct().toString() + "\n");
        writer.write("|One process takes:" + processor.getProcessingDuration() + " \n");
        writer.write("=====================================\n");
    }

}

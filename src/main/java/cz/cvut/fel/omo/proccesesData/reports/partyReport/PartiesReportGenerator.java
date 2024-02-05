package cz.cvut.fel.omo.proccesesData.reports.partyReport;

import cz.cvut.fel.omo.parties.Consumer;
import cz.cvut.fel.omo.parties.Seller;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.processing.Processor;
import cz.cvut.fel.omo.parties.producing.Producer;
import cz.cvut.fel.omo.proccesesData.reports.ReportGenerator;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

/***
 * Generates report for all parties
 */
public class PartiesReportGenerator implements ReportGenerator
{

    private final List<Party> parties;
    private String filepath = "reports/PartyReport";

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
                writer.write("|Party Type: " + party.getPartyType().toString() + "\n");
                writer.write("|Party ID: " + party.getId() + "\n");
                writer.write("--------------------------------------\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void generateProducer(FileWriter writer, Producer producer) throws IOException
    {

        writer.write("=====================================\n");
        writer.write("\n");
        writer.write("=====================================\n");
    }

    private void generateConsumer(FileWriter writer, Consumer consumer) throws IOException
    {
        writer.write("=====================================\n");
        writer.write("|Consumer\n");
        writer.write("=====================================\n");
    }

    private void generateSeller(FileWriter writer, Seller seller) throws IOException
    {
        writer.write("=====================================\n");
        writer.write("|Seller\n");
        writer.write("=====================================\n");
    }

    private void generateProcessor(FileWriter writer, Processor processor) throws IOException
    {
        writer.write("=====================================\n");
        writer.write("|Processor\n");
        writer.write("=====================================\n");
    }

}

package cz.cvut.fel.omo.statisticData.reports;

import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.sendable.Consignment;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;


/***
 * Class that generates a report of the storage of all parties
 * just writes down all ids of consignments in storage of each party
 */

public class StorageReportGenerator implements ReportGenerator
{
    private final List<Party> parties;
    private final String filepath = "reports/StorageReport.txt";

    public StorageReportGenerator(List<Party> parties) {
        this.parties = parties;
    }

    @Override
    public void generateReport() {
        try (FileWriter writer = new FileWriter(filepath)) {
            for (Party party : parties) {
                if (party.getStorage() != null) {
                    writer.write("Party: " + party.getId() + "\n");
                    for (Consignment consignment : party.getStorage().getAllConsignments()) {
                        writer.write("Consignment ID: " + consignment.getId() + ", Product Type: " + consignment.getProductType().toString() + "\n");
                    }
                }
            }
            writer.flush(); // Manually flush the buffer
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
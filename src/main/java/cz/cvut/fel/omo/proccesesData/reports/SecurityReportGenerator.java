package cz.cvut.fel.omo.proccesesData.reports;

import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.transactions.Transaction;

import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class SecurityReportGenerator implements ReportGenerator
{

    private String filepath = "reports/SecurityReport.txt";
    @Override
    public void generateReport()
    {
        try (FileWriter writer = new FileWriter(filepath))
        {
           writer.write("Double spending attempts: \n");
           for (var entry : doubleSpendingMap.entrySet())
           {
               writer.write("Party ID: " + entry.getKey() + " , attempts count: " + entry.getValue() + "\n");
           }
        } catch (IOException e)
        {
            e.printStackTrace();
        }
    }

    private final Map<String, Integer> doubleSpendingMap = new HashMap<>();

    public void reportPartyDoubleSpendingAttempt(Party party)
    {
        String partyId = party.getId();
        Integer attempts = doubleSpendingMap.get(partyId);
        if (attempts == null)
        {
            doubleSpendingMap.put(partyId, 1);
        }
        else
        {
            doubleSpendingMap.put(partyId, attempts+1);
        }

    }
}

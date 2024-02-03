package cz.cvut.fel.omo.proccesesData.reports;

import cz.cvut.fel.omo.parties.interfaces.Party;

import java.util.HashMap;
import java.util.Map;

public class SecurityReportGenerator implements ReportGenerator
{

    @Override
    public void generateReport()
    {
        //TODO implement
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

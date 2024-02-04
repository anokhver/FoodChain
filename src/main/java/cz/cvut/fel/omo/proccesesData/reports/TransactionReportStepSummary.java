package cz.cvut.fel.omo.proccesesData.reports;

import cz.cvut.fel.omo.transactions.Transaction;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TransactionReportStepSummary
{
    private Map<String, PartyInfo> idToDataMap = new HashMap<>();
    private List<Transaction> startedTransactions = new ArrayList<>();
    private List<Transaction> endedTransactions = new ArrayList<>();
    public void addPartyInfo(String partyId, PartyInfo partyInfo)
    {
        idToDataMap.put(partyId, partyInfo);
    }

    public void addStartedTransaction(Transaction transaction)
    {
        startedTransactions.add(transaction);
    }

    public void addEndedTransaction(Transaction transaction)
    {
        endedTransactions.add(transaction);
    }

    public Map<String, PartyInfo> getIdToDataMap()
    {
        return idToDataMap;
    }

    public List<Transaction> getStartedTransactions()
    {
        return startedTransactions;
    }

    public List<Transaction> getEndedTransactions()
    {
        return endedTransactions;
    }
}

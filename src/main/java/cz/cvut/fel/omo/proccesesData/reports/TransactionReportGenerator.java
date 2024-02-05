package cz.cvut.fel.omo.proccesesData.reports;

import cz.cvut.fel.omo.SingletonLogger;
import cz.cvut.fel.omo.comunication.MessageType;
import cz.cvut.fel.omo.comunication.Observer;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.interfaces.PartyType;
import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.time.TimeManager;
import cz.cvut.fel.omo.transactions.Channel;
import cz.cvut.fel.omo.transactions.ChannelManager;
import cz.cvut.fel.omo.transactions.recordsEnums.ChannelType;
import cz.cvut.fel.omo.transactions.Transaction;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
import java.util.logging.Level;
import java.util.stream.Collectors;

public class TransactionReportGenerator implements ReportGenerator, Observer
{
    private final int observerPriority = 6;
    private final Map<Integer, TransactionReportStepSummary> data = new HashMap<>();
    private List<Party> parties = new ArrayList<>();
    public TransactionReportGenerator(List<Party> parties)
    {
        this.parties = parties;
    }

    @Override
    public int getPriotiry()
    {
        return observerPriority;
    }

    @Override
    public void OnNotified(Object sender, MessageType type, Object data)
    {

        if (type == MessageType.Tick)
        {
            int currentTime = (int)data;
            SingletonLogger.getInstance().log(Level.INFO, "Current time: " + currentTime);
            TransactionReportStepSummary stepSummary = new TransactionReportStepSummary();
            for (var party : parties)
            {
                List<Consignment> partiesConsignments = party.getStorage().getAllConsignments().stream().map(Consignment::copyConsignment).collect(Collectors.toList());
                int money = party.getMoney();
                PartyType partyType = party.getPartyType();
                PartyInfo partyInfo = new PartyInfo(partiesConsignments, money, partyType);
                stepSummary.addPartyInfo(party.getId(), partyInfo);
            }
            this.data.put(currentTime, stepSummary);
        }
    }

    @Override
    public void generateReport()
    {
        SingletonLogger.getInstance().log(Level.INFO, "Generating Transaction Report");
        collectTransactionsInformation();
        int currentTime = TimeManager.getInstance().getCurrentTime();
        String filepath = "reports" + File.separator + "TransactionsReport.txt";
        clearFile(filepath);
        for (int i=1;i<=currentTime;i++)
        {
            TransactionReportStepSummary stepSummary = data.get(i);
            writeStepSummaryToFile(filepath,stepSummary, i);
        }
    }

    private void clearFile(String filepath)
    {
        try (FileWriter writer = new FileWriter(filepath))
        {
            writer.write("");
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }

    }

    private void writeStepSummaryToFile(String filepath, TransactionReportStepSummary stepSummary, int stepNumber)
    {
        try (FileWriter writer = new FileWriter(filepath, true))
        {
            writer.write("Step " + stepNumber + "\n\n");
            writer.write("Parties:\n");
            for (var entry : stepSummary.getIdToDataMap().entrySet())
            {
                writer.flush();
                writer.write("Party Id: " + entry.getKey() + "\n");
                PartyInfo partyInfo = entry.getValue();
                writer.write("Type: " + partyInfo.partyType().toString() + "\n");
                writer.write("Money: " + partyInfo.money() + "\n");
                writer.write("Consignments:\n");
                for (Consignment consignment : partyInfo.consignments())
                {
                    writer.write("\t Id: " + consignment.getId() + ", Quantity: " + consignment.getQuantity() + ", Product type: " + consignment.getProductType().toString() + "\n");
                }
                writer.write("\n");
            }

            writer.write("Started transactions:\n");

            for (Transaction transaction : stepSummary.getStartedTransactions())
            {
                Party receiver = transaction.getInvolvedParties().receiver();
                Party sender = transaction.getInvolvedParties().sender();
                writer.write("Transaction Id: " + transaction.getId() + ", From: " + receiver.getId() + ", To: " + sender.getId() +"\n");
            }
            writer.write("\n");

            // Write ended transactions
            writer.write("Ended transactions:\n");
            for (Transaction transaction : stepSummary.getEndedTransactions())
            {
                Party receiver = transaction.getInvolvedParties().receiver();
                Party sender = transaction.getInvolvedParties().sender();
                writer.write("Transaction Id: " + transaction.getId() + ", From: " + receiver.getId() + ", To: " + sender.getId() +"\n");
            }
            writer.write("\n");
        } catch (IOException e)
        {
            e.printStackTrace();
        }
    }

    private void collectTransactionsInformation()
    {
        ChannelManager channelManager = ChannelManager.getInstance();
        Set<ChannelType> channelTypes = channelManager.getAllChannelTypes();
        for (var channelType : channelTypes)
        {
            Channel channel = channelManager.getChannelOfType(channelType);
            Transaction transaction = channel.getLastTransaction();
            while (transaction!=null)
            {
                Integer startTime = transaction.getStartTime();
                Integer endTime = transaction.getEndTime();
                if (startTime!=null && data.containsKey(startTime))
                {
                    data.get(startTime).addStartedTransaction(transaction);
                }
                if (endTime!=null && data.containsKey(endTime))
                {
                    data.get(endTime).addEndedTransaction(transaction);
                }
                transaction=transaction.getPreviousTransaction();
            }
        }
    }
}

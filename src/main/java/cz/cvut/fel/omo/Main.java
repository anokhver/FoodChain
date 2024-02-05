package cz.cvut.fel.omo;

import cz.cvut.fel.omo.parties.*;
import cz.cvut.fel.omo.parties.acceptRequestStrategies.AcceptIfPossibleStrategy;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.processing.MilkProcessor;
import cz.cvut.fel.omo.parties.processing.ProcessingStrategyImpl;
import cz.cvut.fel.omo.parties.processing.Processor;
import cz.cvut.fel.omo.parties.processing.WheatProcessor;
import cz.cvut.fel.omo.parties.productionStrategies.MilkProducer;
import cz.cvut.fel.omo.parties.productionStrategies.Producer;
import cz.cvut.fel.omo.parties.productionStrategies.ProductionStrategyImpl;
import cz.cvut.fel.omo.parties.productionStrategies.WheatProducer;
import cz.cvut.fel.omo.proccesesData.reports.FoodChainReportGenerator;
import cz.cvut.fel.omo.proccesesData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.proccesesData.reports.TransactionReportGenerator;
import cz.cvut.fel.omo.time.TimeManager;

import cz.cvut.fel.omo.storage.LongTermStorageStrategy;
import cz.cvut.fel.omo.transactions.ChannelManager;
import cz.cvut.fel.omo.transactions.ChannelType;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

public class Main
{
    public static void main(String[] args)
    {
        SecurityReportGenerator securityReportGenerator = new SecurityReportGenerator();
        SingletonLogger.getInstance().log(Level.INFO, "Consumer was created in main");
        Consumer consumer = new Consumer(new LongTermStorageStrategy(), 30,securityReportGenerator);
        Processor processor = new MilkProcessor(new AcceptIfPossibleStrategy(), new LongTermStorageStrategy(), new ProcessingStrategyImpl(),30,securityReportGenerator);

        SingletonLogger.getInstance().log(Level.INFO, "Seller was created in main");
        Seller seller = new Seller(new AcceptIfPossibleStrategy(), new LongTermStorageStrategy(), 20,securityReportGenerator);

        SingletonLogger.getInstance().log(Level.INFO, "Producer was     created in main");
        Producer farmer = new MilkProducer(new AcceptIfPossibleStrategy(), new LongTermStorageStrategy(), new ProductionStrategyImpl(), 0,securityReportGenerator);

        SingletonLogger.getInstance().log(Level.INFO, "Adding parties to the observation system");

        ChannelManager.getInstance().getChannelOfType(ChannelType.Dairy).addListener(farmer);
        ChannelManager.getInstance().getChannelOfType(ChannelType.Dairy).addListener(processor);
        ChannelManager.getInstance().getChannelOfType(ChannelType.Dairy).addListener(seller);
        List<Party> allParties = new ArrayList<>();
        allParties.add(consumer);
        allParties.add(seller);
        allParties.add(farmer);
        allParties.add(processor);
        TransactionReportGenerator transactionReportGenerator = new TransactionReportGenerator(allParties);
        FoodChainReportGenerator foodChainReportGenerator = new FoodChainReportGenerator(allParties);
        TimeManager manager = TimeManager.getInstance();
        manager.addObserver(consumer);
        manager.addObserver(farmer);
        manager.addObserver(transactionReportGenerator);
        manager.addObserver(processor);
        try
        {
            Thread.sleep(5500);
            Thread.sleep(8000);
        } catch (InterruptedException e)
        {
            throw new RuntimeException(e);
        }

        manager.cancel();
        securityReportGenerator.generateReport();
        transactionReportGenerator.generateReport();
        foodChainReportGenerator.generateReportFromId(consumer.getStorage().getAllConsignments().get(0).getId());
    }
}
package cz.cvut.fel.omo;

import cz.cvut.fel.omo.parties.*;
import cz.cvut.fel.omo.parties.acceptRequestStrategies.AcceptIfPossibleStrategy;
import cz.cvut.fel.omo.parties.productionStrategies.WheatProductionStrategy;
import cz.cvut.fel.omo.proccesesData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.time.TimeManager;

import cz.cvut.fel.omo.storage.LongTermStorageStrategy;
import cz.cvut.fel.omo.transactions.ChannelManager;
import cz.cvut.fel.omo.transactions.ChannelType;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.logging.Level;

public class Main
{
    public static void main(String[] args)
    {
        SecurityReportGenerator securityReportGenerator = new SecurityReportGenerator();
        Consumer consumer = new Consumer(new LongTermStorageStrategy(), 30,securityReportGenerator);
        SingletonLogger.getInstance().log(Level.INFO, "Consumer was created in main " + consumer.getId());

        Seller seller = new Seller(new AcceptIfPossibleStrategy(), new LongTermStorageStrategy(), 10,securityReportGenerator);
        SingletonLogger.getInstance().log(Level.INFO, "Seller was created in main " + seller.getId());

        Producer farmer = new Producer(new AcceptIfPossibleStrategy(), new LongTermStorageStrategy(), new WheatProductionStrategy(), 0,securityReportGenerator);
        SingletonLogger.getInstance().log(Level.INFO, "Producer was created in main " + farmer.getId());

        SingletonLogger.getInstance().log(Level.INFO, "Adding parties to the observation system");

        ChannelManager.getInstance().getChannelOfType(ChannelType.Grain).addListener(farmer);
        ChannelManager.getInstance().getChannelOfType(ChannelType.Grain).addListener(seller);


        TimeManager manager = TimeManager.getInstance();
        manager.addObserver(consumer);
        manager.addObserver(farmer);
        try
        {
            Thread.sleep(400000);
        } catch (InterruptedException e)
        {
            throw new RuntimeException(e);
        }



        securityReportGenerator.generateReport();

    }
}
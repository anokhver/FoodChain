package cz.cvut.fel.omo;

import cz.cvut.fel.omo.parties.*;
import cz.cvut.fel.omo.parties.acceptRequestStrategies.AcceptIfPossibleStrategy;
import cz.cvut.fel.omo.parties.productionStrategies.WheatProductionStrategy;
import cz.cvut.fel.omo.time.TimeManager;

import cz.cvut.fel.omo.storage.LongTermStorageStrategy;
import cz.cvut.fel.omo.transactions.ChannelManager;
import cz.cvut.fel.omo.transactions.ChannelType;

import java.util.logging.Level;

public class Main
{
    public static void main(String[] args)
    {

        SingletonLogger.getInstance().log(Level.INFO, "Consumer was created in main");
        Consumer consumer = new Consumer(new LongTermStorageStrategy(), 10);

        SingletonLogger.getInstance().log(Level.INFO, "Seller was created in main");
        Seller seller = new Seller(new AcceptIfPossibleStrategy(), new LongTermStorageStrategy(), 10);

        SingletonLogger.getInstance().log(Level.INFO, "Producer was     created in main");
        Producer farmer = new Producer(new AcceptIfPossibleStrategy(), new LongTermStorageStrategy(), new WheatProductionStrategy(), 0);

        SingletonLogger.getInstance().log(Level.INFO, "Adding parties to the observation system");

        ChannelManager.getInstance().getChannelOfType(ChannelType.Grain).addListener(farmer);
        ChannelManager.getInstance().getChannelOfType(ChannelType.Grain).addListener(seller);

        TimeManager manager = TimeManager.getInstance();
        manager.addObserver(consumer);
        manager.addObserver(farmer);

    }
}
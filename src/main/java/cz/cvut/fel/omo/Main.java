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
    //TODO maybe a list of all Parties that take place
    //TODO maybe jsom with default configuration of program (not mandatory but i like the vibe)
    public static void main(String[] args)
    {

        SingletonLogger.getInstance().log(Level.INFO, "Consumer was created");
        Consumer consumer = new Consumer();

        SingletonLogger.getInstance().log(Level.INFO, "Seller was created");
        Seller seller = new Seller(new AcceptIfPossibleStrategy(), new LongTermStorageStrategy());

        SingletonLogger.getInstance().log(Level.INFO, "Producer was created");
        Producer farmer = new Producer(new AcceptIfPossibleStrategy(), new LongTermStorageStrategy(), new WheatProductionStrategy());

        SingletonLogger.getInstance().log(Level.INFO, "Adding parties to the observation system");

        ChannelManager.getInstance().getChannelOfType(ChannelType.Grain).addListener(farmer);
        ChannelManager.getInstance().getChannelOfType(ChannelType.Grain).addListener(seller);



        TimeManager manager = new TimeManager(2000,2000);
        manager.addObserver(consumer);
        manager.addObserver(farmer);

    }
}
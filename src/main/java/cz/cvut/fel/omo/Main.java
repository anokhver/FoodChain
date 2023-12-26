package cz.cvut.fel.omo;

import cz.cvut.fel.omo.parties.AcceptIfPossibleStrategy;
import cz.cvut.fel.omo.time.TimeManager;

import cz.cvut.fel.omo.parties.Consumer;
import cz.cvut.fel.omo.parties.Producer;
import cz.cvut.fel.omo.parties.WheatProductionStrategy;
import cz.cvut.fel.omo.storage.LongTermStorageStrategy;
import cz.cvut.fel.omo.transactions.ChannelManager;
import cz.cvut.fel.omo.transactions.ChannelType;

public class Main
{
    //TODO: something just for it to start
    //maybe some basic execution of one long request
    public static void main(String[] args)
    {
        Consumer consumer = new Consumer();
        Producer farmer = new Producer(new AcceptIfPossibleStrategy(), new LongTermStorageStrategy(), new WheatProductionStrategy());
        ChannelManager.getInstance().getChannelOfType(ChannelType.Grain).addListener(farmer);
        TimeManager manager = new TimeManager(2000,2000);
        manager.addObserver(consumer);
        manager.addObserver(farmer);
    }
}
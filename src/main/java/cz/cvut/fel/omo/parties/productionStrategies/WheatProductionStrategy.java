package cz.cvut.fel.omo.parties.productionStrategies;

import cz.cvut.fel.omo.SingletonLogger;
import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.storage.Storage;

import java.util.logging.Level;

public class WheatProductionStrategy implements ProductionStrategy
{
    int timeCounter = 0;
    final int growingTime = 1;
    final ProductType productType = ProductType.Wheat;
    int outputQuantity = 10;
    @Override
    public void produce(Storage storage)
    {
        timeCounter++;
        //TODO TIME
        if (timeCounter%growingTime == 0)
        {
            Consignment consignment = new Consignment(productType, outputQuantity, 0);
            storage.addConsignment(consignment);
            SingletonLogger.getInstance().log(Level.INFO, "I produced some wheat");
        }
    }
}

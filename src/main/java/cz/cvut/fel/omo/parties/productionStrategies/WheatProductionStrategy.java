package cz.cvut.fel.omo.parties.productionStrategies;

import cz.cvut.fel.omo.SingletonLogger;
import cz.cvut.fel.omo.food.Consignment;
import cz.cvut.fel.omo.food.ProductType;
import cz.cvut.fel.omo.parties.productionStrategies.ProductionStrategy;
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
        if (timeCounter%growingTime == 0)
        {
            Consignment consignment = new Consignment(productType, outputQuantity);
            storage.addConsignment(consignment);
            SingletonLogger.getInstance().log(Level.INFO, "I produced some wheat");
        }
    }
}

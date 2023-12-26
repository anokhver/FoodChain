package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.food.Consignment;
import cz.cvut.fel.omo.food.ProductType;
import cz.cvut.fel.omo.storage.Storage;

public class WheatProductionStrategy implements ProductionStrategy
{
    int timeCounter = 0;
    final int growingTime = 5;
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
            System.out.println("Produced wheat");
        }
    }
}

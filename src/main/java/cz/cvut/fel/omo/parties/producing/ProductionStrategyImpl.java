package cz.cvut.fel.omo.parties.producing;

import cz.cvut.fel.omo.SingletonLogger;
import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.storage.Storage;
import cz.cvut.fel.omo.time.TimeManager;

import java.util.Optional;
import java.util.logging.Level;


/**
 * Class representing production strategy
 */
public class ProductionStrategyImpl implements ProductionStrategy
{
    int timeCounter = 0; // counter for production time
    @Override
    public Optional<Consignment> produce(Storage storage, ProductionInfo productionInfo)
    {
        timeCounter++;
        Optional<Consignment> consignmentOpt = Optional.empty();
        if (timeCounter%productionInfo.productionTime() == 0)
        {
            Consignment consignment = new Consignment(productionInfo.productType(), productionInfo.quantity(), TimeManager.getInstance().getCurrentTime(), productionInfo.daysToExpire());
            storage.addConsignment(consignment);
            SingletonLogger.getInstance().log(Level.INFO, "    Added " + productionInfo.productType().toString() + " " + consignment.getId()  + " in " + storage.getId());
            consignmentOpt = Optional.of(consignment);
        }
        return consignmentOpt;
    }
}

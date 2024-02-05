package cz.cvut.fel.omo.factories;

import cz.cvut.fel.omo.parties.acceptRequestStrategies.DecisionStrategy;
import cz.cvut.fel.omo.parties.productionStrategies.MilkProducer;
import cz.cvut.fel.omo.parties.productionStrategies.Producer;
import cz.cvut.fel.omo.parties.productionStrategies.ProductionStrategy;
import cz.cvut.fel.omo.proccesesData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.storage.StorageStrategy;
import cz.cvut.fel.omo.time.TimeManager;
import cz.cvut.fel.omo.transactions.Channel;
import cz.cvut.fel.omo.transactions.ChannelManager;

public class MilkProducerCreator extends ProducerCreatorImpl implements ProducerFactoryMethod
{


    public MilkProducerCreator(DecisionStrategy decisionStrategy, StorageStrategy storageStrategy,
                               ProductionStrategy productionStrategy, int money, SecurityReportGenerator securityReportGenerator)
    {
        super(decisionStrategy,storageStrategy,productionStrategy,money,securityReportGenerator);
    }
    @Override
    public Producer createProducer()
    {
        return createProducer(ProductType.Milk);
    }
}

package cz.cvut.fel.omo.factories;

import cz.cvut.fel.omo.parties.acceptRequestStrategies.DecisionStrategy;
import cz.cvut.fel.omo.parties.productionStrategies.Producer;
import cz.cvut.fel.omo.parties.productionStrategies.ProductionStrategy;
import cz.cvut.fel.omo.proccesesData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.storage.StorageStrategy;

public class TomatoProducerCreator extends ProducerCreatorImpl implements ProducerFactoryMethod
{
    public TomatoProducerCreator(DecisionStrategy decisionStrategy, StorageStrategy storageStrategy,
                                ProductionStrategy productionStrategy, int money, SecurityReportGenerator securityReportGenerator)
    {
        super(decisionStrategy,storageStrategy,productionStrategy,money,securityReportGenerator);
    }
    @Override
    public Producer createProducer()
    {
        return createProducer(ProductType.Tomato);
    }
}
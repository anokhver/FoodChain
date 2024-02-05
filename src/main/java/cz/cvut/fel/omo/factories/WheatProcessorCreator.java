package cz.cvut.fel.omo.factories;

import cz.cvut.fel.omo.parties.acceptRequestStrategies.DecisionStrategy;
import cz.cvut.fel.omo.parties.processing.ProcessingStrategy;
import cz.cvut.fel.omo.parties.processing.Processor;
import cz.cvut.fel.omo.parties.productionStrategies.Producer;
import cz.cvut.fel.omo.parties.productionStrategies.ProductionStrategy;
import cz.cvut.fel.omo.proccesesData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.storage.StorageStrategy;

public class WheatProcessorCreator extends ProcessorCreatorImpl implements ProcessorFactoryMethod
{


    public WheatProcessorCreator(DecisionStrategy decisionStrategy, StorageStrategy storageStrategy,
                                 ProcessingStrategy processingStrategy, int money, SecurityReportGenerator securityReportGenerator)
    {
        super(decisionStrategy,storageStrategy,processingStrategy,money,securityReportGenerator);
    }
    @Override
    public Processor createProcessor()
    {
        return createProcessor(ProductType.Wheat);
    }
}
package cz.cvut.fel.omo.parties.processing;

import cz.cvut.fel.omo.parties.acceptRequestStrategies.DecisionStrategy;
import cz.cvut.fel.omo.proccesesData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.storage.StorageStrategy;

public class MilkProcessor extends Processor
{
    public MilkProcessor(DecisionStrategy decisionStrategy, StorageStrategy storageStrategy, ProcessingStrategy processingStrategy, int money, SecurityReportGenerator securityReportGenerator)
    {
        super(decisionStrategy, storageStrategy, processingStrategy, money, securityReportGenerator);
        processingInfo = new ProcessingInfo(ProductType.Milk, ProductType.Cheese, 20);
    }
}

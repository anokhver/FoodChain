package cz.cvut.fel.omo.parties.processing;

import cz.cvut.fel.omo.parties.acceptRequestStrategies.DecisionStrategy;
import cz.cvut.fel.omo.proccesesData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.storage.StorageStrategy;

public class TomatoProcessor extends Processor
{
    public TomatoProcessor(DecisionStrategy decisionStrategy, StorageStrategy storageStrategy, ProcessingStrategy processingStrategy, int money, SecurityReportGenerator securityReportGenerator)
    {
        super(decisionStrategy, storageStrategy, processingStrategy, money, securityReportGenerator);
        processingInfo = new ProcessingInfo(ProductType.Tomato, ProductType.Ketchup,15);
    }
}

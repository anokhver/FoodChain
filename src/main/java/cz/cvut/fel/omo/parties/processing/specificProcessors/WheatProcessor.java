package cz.cvut.fel.omo.parties.processing.specificProcessors;

import cz.cvut.fel.omo.parties.acceptRequestStrategies.DecisionStrategy;
import cz.cvut.fel.omo.parties.processing.ProcessingInfo;
import cz.cvut.fel.omo.parties.processing.ProcessingStrategy;
import cz.cvut.fel.omo.parties.processing.Processor;
import cz.cvut.fel.omo.statisticData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.storage.StorageStrategy;

/**
 * Processor for wheat
 * It can process wheat into flour
 * Contains only basic constructor
 */
public class WheatProcessor extends Processor
{
    public WheatProcessor(DecisionStrategy decisionStrategy, StorageStrategy storageStrategy, ProcessingStrategy processingStrategy, int money, SecurityReportGenerator securityReportGenerator)
    {
        super(decisionStrategy, storageStrategy, processingStrategy, money, securityReportGenerator);
        processingInfo = new ProcessingInfo(ProductType.Wheat, ProductType.Flour, 50);
    }
}

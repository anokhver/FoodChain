package cz.cvut.fel.omo.parties.productionStrategies.specificProducers;

import cz.cvut.fel.omo.parties.acceptRequestStrategies.DecisionStrategy;
import cz.cvut.fel.omo.parties.productionStrategies.Producer;
import cz.cvut.fel.omo.parties.productionStrategies.ProductionInfo;
import cz.cvut.fel.omo.parties.productionStrategies.ProductionStrategy;
import cz.cvut.fel.omo.proccesesData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.storage.StorageStrategy;

public class MilkProducer extends Producer
{
    public MilkProducer(DecisionStrategy decisionStrategy, StorageStrategy storageStrategy, ProductionStrategy productionStrategy,
                        int money, SecurityReportGenerator securityReportGenerator)
    {
        super(decisionStrategy, storageStrategy, productionStrategy, money, securityReportGenerator);
        productionInfo = new ProductionInfo(1, 15, ProductType.Milk,4);
    }
}

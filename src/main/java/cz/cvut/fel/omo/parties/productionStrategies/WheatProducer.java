package cz.cvut.fel.omo.parties.productionStrategies;

import cz.cvut.fel.omo.parties.acceptRequestStrategies.DecisionStrategy;
import cz.cvut.fel.omo.proccesesData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.storage.StorageStrategy;

public class WheatProducer extends Producer
{
    public WheatProducer(DecisionStrategy decisionStrategy, StorageStrategy storageStrategy, ProductionStrategy productionStrategy,
                        int money, SecurityReportGenerator securityReportGenerator)
    {
        super(decisionStrategy, storageStrategy, productionStrategy, money, securityReportGenerator);
        productionInfo = new ProductionInfo(5, 10, ProductType.Wheat, 100);
    }
}

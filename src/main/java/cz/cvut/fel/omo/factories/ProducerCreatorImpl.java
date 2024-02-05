package cz.cvut.fel.omo.factories;

import cz.cvut.fel.omo.SingletonLogger;
import cz.cvut.fel.omo.parties.acceptRequestStrategies.DecisionStrategy;
import cz.cvut.fel.omo.parties.productionStrategies.*;
import cz.cvut.fel.omo.parties.productionStrategies.specificProducers.MilkProducer;
import cz.cvut.fel.omo.parties.productionStrategies.specificProducers.PorkProducer;
import cz.cvut.fel.omo.parties.productionStrategies.specificProducers.TomatoProducer;
import cz.cvut.fel.omo.parties.productionStrategies.specificProducers.WheatProducer;
import cz.cvut.fel.omo.proccesesData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.storage.StorageStrategy;
import cz.cvut.fel.omo.time.TimeManager;
import cz.cvut.fel.omo.transactions.Channel;
import cz.cvut.fel.omo.transactions.ChannelManager;

import java.lang.reflect.Type;
import java.util.logging.Level;

public abstract class ProducerCreatorImpl
{
    protected DecisionStrategy decisionStrategy;
    protected StorageStrategy storageStrategy;
    protected ProductionStrategy productionStrategy;
    protected int money;
    protected SecurityReportGenerator securityReportGenerator;

    public ProducerCreatorImpl(DecisionStrategy decisionStrategy, StorageStrategy storageStrategy,
                               ProductionStrategy productionStrategy, int money, SecurityReportGenerator securityReportGenerator)
    {

        this.decisionStrategy = decisionStrategy;
        this.storageStrategy = storageStrategy;
        this.productionStrategy = productionStrategy;
        this.money = money;
        this.securityReportGenerator = securityReportGenerator;
    }
    protected Producer createProducer(ProductType productType)
    {

        Producer producer;
        switch (productType)
        {
            case Milk -> producer = new MilkProducer(decisionStrategy, storageStrategy, productionStrategy, money, securityReportGenerator);
            case Pork -> producer = new PorkProducer(decisionStrategy, storageStrategy, productionStrategy, money, securityReportGenerator);
            case Wheat -> producer = new WheatProducer(decisionStrategy, storageStrategy, productionStrategy, money, securityReportGenerator);
            case Tomato -> producer = new TomatoProducer(decisionStrategy, storageStrategy, productionStrategy, money, securityReportGenerator);
            default -> throw new IllegalArgumentException();
        }
        TimeManager.getInstance().addObserver(producer);
        Channel channel = ChannelManager.getInstance().getChannelOfType(producer.getProducedProductType().getChannelType());
        channel.addListener(producer);
        SingletonLogger.getInstance().log(Level.INFO, "Created " + productType.toString() + " producer\n");
        return producer;
    }
}

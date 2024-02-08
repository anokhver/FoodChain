package cz.cvut.fel.omo.factories;

import cz.cvut.fel.omo.SingletonLogger;
import cz.cvut.fel.omo.parties.acceptRequestStrategies.DecisionStrategy;
import cz.cvut.fel.omo.parties.processing.ProcessingStrategy;
import cz.cvut.fel.omo.parties.processing.Processor;
import cz.cvut.fel.omo.parties.processing.specificProcessors.MilkProcessor;
import cz.cvut.fel.omo.parties.processing.specificProcessors.TomatoProcessor;
import cz.cvut.fel.omo.parties.processing.specificProcessors.WheatProcessor;
import cz.cvut.fel.omo.statisticData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.storage.StorageStrategy;
import cz.cvut.fel.omo.time.TimeManager;
import cz.cvut.fel.omo.transactions.Channel;
import cz.cvut.fel.omo.transactions.ChannelManager;

import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class ProcessorCreatorImpl
{
    protected DecisionStrategy decisionStrategy;
    protected StorageStrategy storageStrategy;
    protected ProcessingStrategy processingStrategy;
    protected int money;
    protected SecurityReportGenerator securityReportGenerator;
    private static Logger logger = SingletonLogger.getInstance();

    public ProcessorCreatorImpl(DecisionStrategy decisionStrategy, StorageStrategy storageStrategy,
                                ProcessingStrategy processingStrategy, int money, SecurityReportGenerator securityReportGenerator)
    {

        this.decisionStrategy = decisionStrategy;
        this.storageStrategy = storageStrategy;
        this.processingStrategy = processingStrategy;
        this.money = money;
        this.securityReportGenerator = securityReportGenerator;
    }
    protected Processor createProcessor(ProductType productType)
    {

        Processor processor;
        switch (productType)
        {
            case Milk -> processor = new MilkProcessor(decisionStrategy, storageStrategy, processingStrategy, money, securityReportGenerator);
            case Wheat -> processor = new WheatProcessor(decisionStrategy, storageStrategy, processingStrategy, money, securityReportGenerator);
            case Tomato -> processor = new TomatoProcessor(decisionStrategy, storageStrategy, processingStrategy, money, securityReportGenerator);
            default -> throw new IllegalArgumentException();
        }
        TimeManager.getInstance().addObserver(processor);
        Channel channel = ChannelManager.getInstance().getChannelOfType(processor.getInitialProductType().getChannelType());
        channel.addListener(processor);
        logger.log(Level.INFO, "Created " + productType + " processor\n");
        return processor;
    }
}

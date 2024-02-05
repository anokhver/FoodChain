package cz.cvut.fel.omo.factories;

import cz.cvut.fel.omo.SingletonLogger;
import cz.cvut.fel.omo.parties.Consumer;
import cz.cvut.fel.omo.parties.Seller;
import cz.cvut.fel.omo.parties.acceptRequestStrategies.AcceptIfPossibleStrategy;
import cz.cvut.fel.omo.parties.acceptRequestStrategies.DecisionStrategy;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.processing.Processor;
import cz.cvut.fel.omo.parties.productionStrategies.Producer;
import cz.cvut.fel.omo.parties.productionStrategies.ProductionStrategy;
import cz.cvut.fel.omo.parties.productionStrategies.ProductionStrategyImpl;
import cz.cvut.fel.omo.proccesesData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.storage.LongTermStorageStrategy;
import cz.cvut.fel.omo.storage.ShortTermStorageStrategy;
import cz.cvut.fel.omo.storage.StorageStrategy;
import cz.cvut.fel.omo.time.TimeManager;
import cz.cvut.fel.omo.transactions.Channel;
import cz.cvut.fel.omo.transactions.ChannelManager;
import cz.cvut.fel.omo.transactions.ChannelType;

import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.logging.Level;

public class NormalAbstractFactory implements AbstractPartyFactory
{
    private List<ProducerFactoryMethod> producerCreators;
    private List<ProcessorFactoryMethod> processorCreators;
    private SecurityReportGenerator securityReportGenerator;
    private DecisionStrategy decisionStrategy = new AcceptIfPossibleStrategy();
    private List<Party> allParties;
    public NormalAbstractFactory(List<ProducerFactoryMethod> producerCreators, List<ProcessorFactoryMethod> processorCreators, SecurityReportGenerator securityReportGenerator, List<Party> allParties)
    {
        this.producerCreators = producerCreators;
        this.processorCreators = processorCreators;
        this.securityReportGenerator = securityReportGenerator;
        this.allParties = allParties;
    }
    @Override
    public Producer createProducer()
    {
        Random rand = new Random();
        int producerCreatorsSize = producerCreators.size();
        ProducerFactoryMethod producerCreator = producerCreators.get(rand.nextInt(producerCreatorsSize));
        Producer producer = producerCreator.createProducer();
        allParties.add(producer);
        return producer;
    }

    @Override
    public Processor createProcessor()
    {
        Random rand = new Random();
        int processorCreatorsSize = processorCreators.size();
        ProcessorFactoryMethod processorCreator = processorCreators.get(rand.nextInt(processorCreatorsSize));
        Processor processor = processorCreator.createProcessor();
        allParties.add(processor);
        return processor;
    }

    @Override
    public Seller createSeller()
    {
        Seller seller =  new Seller(decisionStrategy, new ShortTermStorageStrategy(), 50, securityReportGenerator);
        allParties.add(seller);
        Set<ChannelType> channelTypes = ChannelManager.getInstance().getAllChannelTypes();
        for (var channelType : channelTypes)
        {
            Channel channel = ChannelManager.getInstance().getChannelOfType(channelType);
            channel.addListener(seller);
        }
        SingletonLogger.getInstance().log(Level.INFO, "Created seller\n");
        return seller;
    }

    @Override
    public Consumer createConsumer()
    {
        Consumer consumer = new Consumer(new LongTermStorageStrategy(), 30, securityReportGenerator);
        allParties.add(consumer);
        TimeManager.getInstance().addObserver(consumer);
        SingletonLogger.getInstance().log(Level.INFO, "Created consumer\n");
        return consumer;
    }
}

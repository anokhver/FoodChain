package cz.cvut.fel.omo.factories;

import cz.cvut.fel.omo.SingletonLogger;
import cz.cvut.fel.omo.parties.Consumer;
import cz.cvut.fel.omo.parties.Seller;
import cz.cvut.fel.omo.parties.acceptRequestStrategies.AcceptIfPossibleStrategy;
import cz.cvut.fel.omo.parties.acceptRequestStrategies.DecisionStrategy;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.processing.Processor;
import cz.cvut.fel.omo.parties.producing.Producer;
import cz.cvut.fel.omo.statisticData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.storage.LongTermStorageStrategy;
import cz.cvut.fel.omo.storage.ShortTermStorageStrategy;
import cz.cvut.fel.omo.time.TimeManager;
import cz.cvut.fel.omo.transactions.Channel;
import cz.cvut.fel.omo.transactions.ChannelManager;
import cz.cvut.fel.omo.transactions.recordsEnums.ChannelType;

import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

public class NormalAbstractFactory implements AbstractPartyFactory
{
    private final List<ProducerFactoryMethod> producerCreators;
    private final List<ProcessorFactoryMethod> processorCreators;
    private final SecurityReportGenerator securityReportGenerator;
    private final DecisionStrategy decisionStrategy = new AcceptIfPossibleStrategy();
    private final List<Party> allParties;

    private static final Logger logger = SingletonLogger.getInstance();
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
        logger.log(Level.INFO, "Created seller\n");
        return seller;
    }

    @Override
    public Consumer createConsumer()
    {
        Consumer consumer = new Consumer(new LongTermStorageStrategy(), 30, securityReportGenerator);
        allParties.add(consumer);
        TimeManager.getInstance().addObserver(consumer);
        logger.log(Level.INFO, "Created consumer\n");
        return consumer;
    }
}

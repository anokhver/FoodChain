package cz.cvut.fel.omo;

import cz.cvut.fel.omo.factories.*;
import cz.cvut.fel.omo.parties.Consumer;
import cz.cvut.fel.omo.parties.Seller;
import cz.cvut.fel.omo.parties.acceptRequestStrategies.AcceptIfPossibleStrategy;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.processing.ProcessingStrategyImpl;
import cz.cvut.fel.omo.parties.processing.Processor;
import cz.cvut.fel.omo.parties.producing.Producer;
import cz.cvut.fel.omo.parties.producing.ProductionStrategyImpl;
import cz.cvut.fel.omo.proccesesData.reports.FoodChainReportGenerator;
import cz.cvut.fel.omo.proccesesData.reports.PartiesReportGenerator;
import cz.cvut.fel.omo.proccesesData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.proccesesData.reports.TransactionReportGenerator;
import cz.cvut.fel.omo.storage.LongTermStorageStrategy;
import cz.cvut.fel.omo.storage.ShortTermStorageStrategy;
import cz.cvut.fel.omo.time.TimeManager;

import java.util.ArrayList;
import java.util.List;

public class Main
{
    public static void main(String[] args)
    {
        SecurityReportGenerator securityReportGenerator = new SecurityReportGenerator();

        TimeManager timeManager = TimeManager.getInstance();

        List<ProcessorFactoryMethod> processorCreators = new ArrayList<>();
        processorCreators.add(new MilkProcessorCreator(new AcceptIfPossibleStrategy(), new LongTermStorageStrategy(), new ProcessingStrategyImpl(), 20,securityReportGenerator));
        processorCreators.add(new TomatoProcessorCreator(new AcceptIfPossibleStrategy(), new ShortTermStorageStrategy(), new ProcessingStrategyImpl(), 15,securityReportGenerator));
        processorCreators.add(new WheatProcessorCreator(new AcceptIfPossibleStrategy(), new LongTermStorageStrategy(), new ProcessingStrategyImpl(), 40,securityReportGenerator));

        List<ProducerFactoryMethod> producerCreators = new ArrayList<>();
        producerCreators.add(new WheatProducerCreator(new AcceptIfPossibleStrategy(), new LongTermStorageStrategy(), new ProductionStrategyImpl(), 0,securityReportGenerator));
        producerCreators.add(new MilkProducerCreator(new AcceptIfPossibleStrategy(), new ShortTermStorageStrategy(), new ProductionStrategyImpl(), 5,securityReportGenerator));
        producerCreators.add(new PorkProducerCreator(new AcceptIfPossibleStrategy(), new LongTermStorageStrategy(), new ProductionStrategyImpl(), 10,securityReportGenerator));
        producerCreators.add(new TomatoProducerCreator(new AcceptIfPossibleStrategy(), new ShortTermStorageStrategy(), new ProductionStrategyImpl(), 15,securityReportGenerator));

        List<Party> allParties = new ArrayList<>();

        AbstractPartyFactory partyFactory = new NormalAbstractFactory(producerCreators, processorCreators, securityReportGenerator, allParties);

        Consumer consumer1 = partyFactory.createConsumer();
        Consumer consumer2 = partyFactory.createConsumer();
        Consumer consumer3 = partyFactory.createConsumer();
        Consumer consumer4 = partyFactory.createConsumer();
        Consumer consumer5 = partyFactory.createConsumer();

        Producer producer1 = partyFactory.createProducer();
        Producer producer2 = partyFactory.createProducer();
        Producer producer3 = partyFactory.createProducer();
        Producer producer4 = partyFactory.createProducer();
        Producer producer5 = partyFactory.createProducer();
        Producer producer6 = partyFactory.createProducer();
        Producer producer7 = partyFactory.createProducer();

        Seller seller1 = partyFactory.createSeller();
        Seller seller2 = partyFactory.createSeller();
        Seller seller3 = partyFactory.createSeller();
        Seller seller4 = partyFactory.createSeller();
        Seller seller5 = partyFactory.createSeller();

        Processor processor1 = partyFactory.createProcessor();
        Processor processor2 = partyFactory.createProcessor();
        Processor processor3 = partyFactory.createProcessor();
        Processor processor4 = partyFactory.createProcessor();
        Processor processor5 = partyFactory.createProcessor();

        FoodChainReportGenerator foodChainReportGenerator = new FoodChainReportGenerator(allParties);
        TransactionReportGenerator transactionReportGenerator = new TransactionReportGenerator(allParties);
        PartiesReportGenerator partiesReportGenerator = new PartiesReportGenerator(allParties);

        timeManager.addObserver(transactionReportGenerator);

        try
        {
            Thread.sleep(10500);
        } catch (InterruptedException e)
        {
            throw new RuntimeException(e);
        }
        timeManager.cancel();
        securityReportGenerator.generateReport();
        transactionReportGenerator.generateReport();
        foodChainReportGenerator.generateReportFromId(consumer1.getStorage().getAllConsignments().get(0).getId());
        partiesReportGenerator.generateReport();
    }
}
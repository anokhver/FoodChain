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
import cz.cvut.fel.omo.proccesesData.reports.StorageReportGenerator;
import cz.cvut.fel.omo.time.TimeManager;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main
{

    private static void cleanReportsFolder()
    {
        Path reportsDir = Paths.get("reports");
        try {
            Files.newDirectoryStream(reportsDir).forEach(file -> {
                try {
                    Files.delete(file);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args)
    {


        Scanner scanner = new Scanner(System.in);
        String input = "";

        do {
            System.out.println("Enter 'start' to begin the program or 'exit' to finish:");
            System.out.println("PS: Be careful all reports from previous runs will be cleaned. Move them if you want to keep them.");
            input = scanner.nextLine();
        } while (!input.equals("start") && !input.equals("exit"));

        if (input.equals("exit")) {
            System.exit(0);
        }
        cleanReportsFolder();


        long milliseconds;
        do {
            System.out.println("Enter the number of milliseconds the program should run for (between 1000 and 36000):");
            milliseconds = scanner.nextLong();
        } while (milliseconds < 1000 || milliseconds > 3600000);


        SecurityReportGenerator securityReportGenerator = new SecurityReportGenerator();

        TimeManager timeManager = TimeManager.getInstance();

        // Creating factories for producers and processors
        List<ProcessorFactoryMethod> processorCreators = new ArrayList<>();
        processorCreators.add(new MilkProcessorCreator(new AcceptIfPossibleStrategy(), new LongTermStorageStrategy(), new ProcessingStrategyImpl(), 20, securityReportGenerator));
        processorCreators.add(new TomatoProcessorCreator(new AcceptIfPossibleStrategy(), new ShortTermStorageStrategy(), new ProcessingStrategyImpl(), 15, securityReportGenerator));
        processorCreators.add(new WheatProcessorCreator(new AcceptIfPossibleStrategy(), new LongTermStorageStrategy(), new ProcessingStrategyImpl(), 40, securityReportGenerator));

        List<ProducerFactoryMethod> producerCreators = new ArrayList<>();
        producerCreators.add(new WheatProducerCreator(new AcceptIfPossibleStrategy(), new LongTermStorageStrategy(), new ProductionStrategyImpl(), 0, securityReportGenerator));
        producerCreators.add(new MilkProducerCreator(new AcceptIfPossibleStrategy(), new ShortTermStorageStrategy(), new ProductionStrategyImpl(), 5, securityReportGenerator));
        producerCreators.add(new PorkProducerCreator(new AcceptIfPossibleStrategy(), new LongTermStorageStrategy(), new ProductionStrategyImpl(), 10, securityReportGenerator));
        producerCreators.add(new TomatoProducerCreator(new AcceptIfPossibleStrategy(), new ShortTermStorageStrategy(), new ProductionStrategyImpl(), 15, securityReportGenerator));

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


        //creating instances for future reports
        FoodChainReportGenerator foodChainReportGenerator = new FoodChainReportGenerator(allParties);
        TransactionReportGenerator transactionReportGenerator = new TransactionReportGenerator(allParties);
        PartiesReportGenerator partiesReportGenerator = new PartiesReportGenerator(allParties);
        StorageReportGenerator storageReportGenerator = new StorageReportGenerator(allParties);

        timeManager.addObserver(transactionReportGenerator);

        //Finishing the simulation
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        timeManager.cancel();

        //Generating reports
        String reportInput = "";
        while (!reportInput.equals("exit")) {
            System.out.println("Which report do you want to generate? Enter corresponding number:");
            System.out.println("1. Security Report: For each party writes how many times it tried to sell an already sold consignment (if any).");
            System.out.println("2. Transaction Report: reports info for each made transaction.");
            System.out.println("3. Food Chain Report: reports all the parties involved in the production of a consignment.");
            System.out.println("4. Parties Report: reports all the parties involved in finished simulation.");
            System.out.println("5. Storage Report: reports all id's the consignments in storage of each party.");
            System.out.println("Enter 'exit' to finish generating reports:");
            reportInput = scanner.next();

            if (reportInput.equals("exit")) {
                break;
            }

            int reportChoice = Integer.parseInt(reportInput);

            switch (reportChoice) {
                case 1 -> securityReportGenerator.generateReport();
                case 2 -> transactionReportGenerator.generateReport();
                case 3 -> {
                    System.out.println("Enter the ID of the consignment for the Food Chain Report:");
                    System.out.println("You an get id of consignments from Storage Report.");
                    String consignmentId = scanner.next();
                    foodChainReportGenerator.generateReportFromId(consignmentId);
                }
                case 4 -> partiesReportGenerator.generateReport();
                case 5 -> storageReportGenerator.generateReport();
                default ->
                        System.out.println("Invalid choice. Please enter a number between 1 and 5.");
            }
        }

    }
}
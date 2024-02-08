package cz.cvut.fel.omo;

import cz.cvut.fel.omo.factories.*;
import cz.cvut.fel.omo.parties.acceptRequestStrategies.AcceptIfPossibleStrategy;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.processing.ProcessingStrategyImpl;
import cz.cvut.fel.omo.parties.producing.ProductionStrategyImpl;
import cz.cvut.fel.omo.statisticData.reports.*;
import cz.cvut.fel.omo.storage.LongTermStorageStrategy;
import cz.cvut.fel.omo.storage.ShortTermStorageStrategy;
import cz.cvut.fel.omo.time.TimeManager;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class FoodChainSimulation
{

    private static final int producersNum=7;
    private static final int processorsNum=5;
    private static final int sellersNum=5;
    private static final int consumersNum=5;

    private static FoodChainReportGenerator foodChainReportGenerator;
    private static TransactionReportGenerator transactionReportGenerator;
    private static PartiesReportGenerator partiesReportGenerator;
    private static StorageReportGenerator storageReportGenerator;
    private static final SecurityReportGenerator securityReportGenerator = new SecurityReportGenerator();

    private static TimeManager timeManager;

    private static final Logger logger = SingletonLogger.getInstance();

    private static void cleanReportsFolder()
    {
        Path reportsDir = Paths.get("reports");
        try {
            Files.newDirectoryStream(reportsDir).forEach(file -> {
                try {
                    Files.delete(file);
                } catch (IOException e) {
                    logger.log(Level.WARNING, "Couldn't delete a report", e);
                }
            });
        } catch (IOException e) {
            logger.log(Level.WARNING, "Directory stream error", e);
        }
    }

    private static void waitForUserToStartSimulation()
    {
        Scanner scanner = new Scanner(System.in);
        String input;

        do {
            System.out.println("Enter 'start' to begin the program or 'exit' to finish:");
            System.out.println("PS: Be careful all reports from previous runs will be cleaned. Move them if you want to keep them.");
            input = scanner.nextLine();
        } while (!input.equals("start") && !input.equals("exit"));

        if (input.equals("exit")) {
            System.exit(0);
        }
        cleanReportsFolder();
    }

    private static int inputSimulationDuration()
    {
        Scanner scanner = new Scanner(System.in);
        int steps;
        do {
            System.out.println("Enter the number of steps in simulation");
            steps = scanner.nextInt();
        } while (steps < 1 || steps > 100);
        return steps;
    }

    private static void createParties(List<Party> allParties)
    {
        List<ProcessorFactoryMethod> processorCreators = new ArrayList<>();
        processorCreators.add(new MilkProcessorCreator(new AcceptIfPossibleStrategy(), new LongTermStorageStrategy(), new ProcessingStrategyImpl(), 20, securityReportGenerator));
        processorCreators.add(new TomatoProcessorCreator(new AcceptIfPossibleStrategy(), new ShortTermStorageStrategy(), new ProcessingStrategyImpl(), 15, securityReportGenerator));
        processorCreators.add(new WheatProcessorCreator(new AcceptIfPossibleStrategy(), new LongTermStorageStrategy(), new ProcessingStrategyImpl(), 40, securityReportGenerator));

        List<ProducerFactoryMethod> producerCreators = new ArrayList<>();
        producerCreators.add(new WheatProducerCreator(new AcceptIfPossibleStrategy(), new LongTermStorageStrategy(), new ProductionStrategyImpl(), 0, securityReportGenerator));
        producerCreators.add(new MilkProducerCreator(new AcceptIfPossibleStrategy(), new ShortTermStorageStrategy(), new ProductionStrategyImpl(), 5, securityReportGenerator));
        producerCreators.add(new PorkProducerCreator(new AcceptIfPossibleStrategy(), new LongTermStorageStrategy(), new ProductionStrategyImpl(), 10, securityReportGenerator));
        producerCreators.add(new TomatoProducerCreator(new AcceptIfPossibleStrategy(), new ShortTermStorageStrategy(), new ProductionStrategyImpl(), 15, securityReportGenerator));

        AbstractPartyFactory partyFactory = new NormalAbstractFactory(producerCreators, processorCreators, securityReportGenerator, allParties);

        for (int i=0;i<producersNum;i++)
            partyFactory.createProducer();
        for (int i=0;i<processorsNum;i++)
            partyFactory.createProcessor();
        for (int i=0;i<sellersNum;i++)
            partyFactory.createSeller();
        for (int i=0;i<consumersNum;i++)
            partyFactory.createConsumer();
    }

    private static void createTimeManager()
    {
        timeManager = TimeManager.getInstance();

    }


    private static void createReportGenerators(List<Party> allParties)
    {
        foodChainReportGenerator = new FoodChainReportGenerator(allParties);
        transactionReportGenerator = new TransactionReportGenerator(allParties);
        partiesReportGenerator = new PartiesReportGenerator(allParties);
        storageReportGenerator = new StorageReportGenerator(allParties);
    }

    private static void generateReports()
    {
        String reportInput;
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("Which report do you want to generate? Enter corresponding number:");
            System.out.println("1. Security Report: For each party writes how many times it tried to sell an already sold consignment (if any).");
            System.out.println("2. Transaction Report: reports info for each made transaction.");
            System.out.println("3. Food Chain Report: reports all the parties involved in the production of a consignment.");
            System.out.println("4. Parties Report: reports all the parties involved in finished simulation.");
            System.out.println("5. Storage Report: reports all id's the consignments in storage of each party.");
            System.out.println("Enter 'exit' to finish generating reports:");
            reportInput = scanner.next();



            int reportChoice;
            try
            {
                reportChoice = Integer.parseInt(reportInput);
            }
            catch (NumberFormatException e)
            {
                continue;
            }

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
        } while (reportInput.compareTo("exit")!=0);
    }


    public static void main(String[] args)
    {

        waitForUserToStartSimulation();
        int steps = inputSimulationDuration();
        List<Party> allParties = new ArrayList<>();
        createTimeManager();
        createParties(allParties);
        createReportGenerators(allParties);
        timeManager.addObserver(transactionReportGenerator);


        //Finishing the simulation
        try {
            Thread.sleep(steps*1000);
        } catch (InterruptedException e) {
            logger.log(Level.SEVERE, "Thread sleep interrupted", e);
            throw new RuntimeException(e);
        }
        timeManager.cancel();
        generateReports();

    }
}
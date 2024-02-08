package cz.cvut.fel.omo.parties.producing;

import cz.cvut.fel.omo.SingletonLogger;
import cz.cvut.fel.omo.comunication.MessageType;
import cz.cvut.fel.omo.comunication.Observer;
import cz.cvut.fel.omo.parties.BasicReceiver;
import cz.cvut.fel.omo.parties.acceptRequestStrategies.DecisionStrategy;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.interfaces.PartyType;
import cz.cvut.fel.omo.parties.interfaces.RequestManager;
import cz.cvut.fel.omo.parties.interfaces.RequestReceiver;
import cz.cvut.fel.omo.statisticData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.storage.StorageStrategy;
import cz.cvut.fel.omo.transactions.Transaction;
import cz.cvut.fel.omo.transactions.TransactionReceiveResult;
import cz.cvut.fel.omo.transactions.recordsEnums.Request;

import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;


/**
 * Producer is a party that produces products and stores them in storage
 * Is the first party in the chain
 */
public abstract class Producer extends Party implements RequestManager, Observer
{
    protected ProductionInfo productionInfo;    // info about production
    private final RequestReceiver receiver;
    private final ProductionStrategy productionStrategy; // strategy for production

    private final int observerPriority = 2;
    private static final Logger logger = SingletonLogger.getInstance();

    /***
     * Constructor for Producer
     * @param decisionStrategy strategy for decision
     * @param storageStrategy strategy for storage
     * @param productionStrategy strategy for production
     * @param money starting money
     * @param securityReportGenerator passed to be later used for generating security reports
     */
    public Producer(DecisionStrategy decisionStrategy, StorageStrategy storageStrategy, ProductionStrategy productionStrategy,
                    int money, SecurityReportGenerator securityReportGenerator)
    {
        super(PartyType.enPRODUCER, "producerCon.json", storageStrategy, money, securityReportGenerator);
        this.productionStrategy = productionStrategy;
        receiver = new BasicReceiver(this, decisionStrategy);
    }


    @Override
    public Transaction manageRequest(Request request)
    {

        TransactionReceiveResult result = receiver.receiveRequest(request);
        if (result.isAccepted())
        {
            return result.getTransaction();
        }
        return null;
    }

    /***
     * Produces product and stores it in storage
     */
    private void produce()
    {
        Optional<Consignment> newConsignmentOpt = productionStrategy.produce(storage, productionInfo);
        if (newConsignmentOpt.isPresent())
        {
            Consignment newConsignment = newConsignmentOpt.get();
            logger.log(Level.INFO, "Producer " + this.getId() + " produced " + newConsignment.getProductType().toString() + "\n");
        }
    }


    @Override
    public int getPriority()
    {
        return observerPriority;
    }

    @Override
    public void OnNotified(Object sender, MessageType type, Object data)
    {
        if (type == MessageType.Tick) {
            produce();
        }
    }

    public ProductionInfo getProductionInfo()
    {
        return productionInfo;
    }

    public ProductType getProducedProductType()
    {
        return productionInfo.productType();
    }
}

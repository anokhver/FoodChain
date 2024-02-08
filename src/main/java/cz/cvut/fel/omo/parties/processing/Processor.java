package cz.cvut.fel.omo.parties.processing;

import cz.cvut.fel.omo.comunication.MessageType;
import cz.cvut.fel.omo.comunication.Observer;
import cz.cvut.fel.omo.parties.BasicReceiver;
import cz.cvut.fel.omo.parties.BasicSender;
import cz.cvut.fel.omo.parties.acceptRequestStrategies.DecisionStrategy;
import cz.cvut.fel.omo.parties.interfaces.*;
import cz.cvut.fel.omo.statisticData.certificates.CertificateProccesing;
import cz.cvut.fel.omo.statisticData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.interfaces.RequestManager;
import cz.cvut.fel.omo.parties.interfaces.RequestReceiver;
import cz.cvut.fel.omo.parties.interfaces.RequestSender;
import cz.cvut.fel.omo.storage.StorageStrategy;
import cz.cvut.fel.omo.transactions.*;
import cz.cvut.fel.omo.transactions.recordsEnums.ChannelType;
import cz.cvut.fel.omo.transactions.recordsEnums.Request;
import cz.cvut.fel.omo.transactions.recordsEnums.TransactionData;
import cz.cvut.fel.omo.transactions.recordsEnums.TransactionInvolvedParties;
import cz.cvut.fel.omo.transactions.TransactionReceiveResult;

import java.util.List;


/***
 * Abstract class for processors
 * Contains basic methods for processing and sending requests
 */
public abstract class Processor extends Party implements RequestManager, RequestSender, Observer
{
    private final int observerPriority = 4;
    private final int processingDuration = 1; // for how long is one package of consignment processed in ticks
    protected ProcessingInfo processingInfo; // info about what is processed into what
    private final RequestReceiver receiver;
    private final RequestSender sender;
    private final ProcessingStrategy processingStrategy; // strategy for processing

    /***
     * Constructor for processor
     * @param decisionStrategy strategy for decision
     * @param storageStrategy strategy for storage
     * @param processingStrategy strategy for processing
     * @param money starting money of the party
     * @param securityReportGenerator passed to be later used for generating security reports
     */
    public Processor(DecisionStrategy decisionStrategy, StorageStrategy storageStrategy, ProcessingStrategy processingStrategy, int money, SecurityReportGenerator securityReportGenerator)
    {
        super(PartyType.enPROCESSOR, "processorCon.json",storageStrategy, money, securityReportGenerator);
        this.sender = new BasicSender();
        this.processingStrategy = processingStrategy;
        receiver=new BasicReceiver(this, decisionStrategy);
    }

    @Override
    public Transaction manageRequest(Request request)
    {
        TransactionReceiveResult result =  receiver.receiveRequest(request);
        if (result.isAccepted())
        {
            return result.getTransaction();
        }
        if (result.isDeclined())
        {
            return null;
        }

        Request newRequest = new Request(this, request.productType(), request.quantity(),
                request.price()-priceDifference);
        if (newRequest.price()<=0)
            return null;
        Transaction previousTransactionInChain = sendRequest(newRequest);
        if (previousTransactionInChain == null)
            return null;

        ChannelType type = request.productType().getChannelType();
        Channel channel = ChannelManager.getInstance().getChannelOfType(type);
        TransactionInvolvedParties parties = new TransactionInvolvedParties(request.sender(),this);
        TransactionData data = new TransactionData(previousTransactionInChain.getData().product(), request.price());
        Transaction transaction = channel.createTransaction(parties, data,false);
        previousTransactionInChain.addObserver(transaction);
        return transaction;
    }

    /***
     * Processes the consignment
     */
    private void process()
    {
        ProductType initial = processingInfo.initialProduct();
        List<Consignment> consignments = storage.getAllConsignments();

        for (var cons : consignments)
        {
            if (cons.getProductType().equals(initial))
            {
                storage.removeConsignment(cons);
                Consignment processedConsignment = processingStrategy.process(cons, processingInfo);
                createCertificateProccesing(cons, processedConsignment);
                storage.addConsignment(processedConsignment);
                break;
            }
        }
    }


    /***
     * Creates signs and adds processing certificate to the party
     * @param intialConsignment consignment before processing
     * @param resultingConsignment consignment after processing
     */
    private void createCertificateProccesing(Consignment intialConsignment, Consignment resultingConsignment)
    {
        CertificateProccesing certificateProccesing =  new CertificateProccesing(processingDuration,
                this.getId(), intialConsignment.generateConsignmentInfo(),
                resultingConsignment.generateConsignmentInfo());
        signCertificate(certificateProccesing);
        addCertificate(certificateProccesing, resultingConsignment);
    }


    /***
     * Buys initial product
     */
    private void buyInitialProduct()
    {
        ProductType productType = processingInfo.initialProduct();
        int quantity = 3;
        int price = 5;
        if (price>money)
            return;
        Request request = new Request(this, productType, quantity, price);
        sendRequest(request);
    }

    @Override
    public Transaction sendRequest(Request request)
    {
        return sender.sendRequest(request);
    }

    @Override
    public void OnNotified(Object sender, MessageType type, Object data)
    {
        if (type==MessageType.Tick)
        {
            buyInitialProduct();
            process();
        }
    }

    public ProductType getInitialProductType()
    {
        return processingInfo.initialProduct();
    }
    public int getProcessingDuration()
    {
        return processingDuration;
    }
    public ProcessingInfo getProcessingInfo()
    {
        return processingInfo;
    }
    public int getPriority()
    {
        return observerPriority;
    }

}

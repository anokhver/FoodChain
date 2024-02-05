package cz.cvut.fel.omo.parties.processing;

import cz.cvut.fel.omo.comunication.MessageType;
import cz.cvut.fel.omo.comunication.Observer;
import cz.cvut.fel.omo.parties.BasicReceiver;
import cz.cvut.fel.omo.parties.BasicSender;
import cz.cvut.fel.omo.parties.acceptRequestStrategies.DecisionStrategy;
import cz.cvut.fel.omo.parties.interfaces.*;
import cz.cvut.fel.omo.proccesesData.certificates.CertificateProccesing;
import cz.cvut.fel.omo.proccesesData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.interfaces.RequestManager;
import cz.cvut.fel.omo.parties.interfaces.RequestReceiver;
import cz.cvut.fel.omo.parties.interfaces.RequestSender;
import cz.cvut.fel.omo.storage.StorageStrategy;
import cz.cvut.fel.omo.transactions.*;

import java.util.List;


public abstract class Processor extends Party implements RequestManager, RequestSender, Observer
{
    private final int observerPriority = 5;

    private final int processingDuration = 1;
    protected ProcessingInfo processingInfo;
    private final RequestReceiver receiver;
    private final RequestSender sender;

    private final ProcessingStrategy processingStrategy;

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
                                            request.maxDuration(), request.currentDuration()+1,
                                            request.price());
        return sendRequest(newRequest);
    }

    private void process()
    {
        ProductType initial = processingStrategy.getInitialProductType();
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
     * Creates signs and adds certificate to the party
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


    @Override
    public Transaction sendRequest(Request request)
    {
        return sender.sendRequest(request);
    }

    @Override
    public int getPriotiry()
    {
        return observerPriority;
    }

    @Override
    public void OnNotified(Object sender, MessageType type, Object data)
    {
        if (type==MessageType.Tick)
        {
            process();
        }
    }
}

package cz.cvut.fel.omo.parties.productionStrategies;

import cz.cvut.fel.omo.SingletonLogger;
import cz.cvut.fel.omo.comunication.MessageType;
import cz.cvut.fel.omo.comunication.Observer;
import cz.cvut.fel.omo.parties.BasicReceiver;
import cz.cvut.fel.omo.parties.acceptRequestStrategies.DecisionStrategy;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.interfaces.PartyType;
import cz.cvut.fel.omo.parties.interfaces.RequestManager;
import cz.cvut.fel.omo.parties.interfaces.RequestReceiver;
import cz.cvut.fel.omo.parties.productionStrategies.ProductionInfo;
import cz.cvut.fel.omo.parties.productionStrategies.ProductionStrategy;
import cz.cvut.fel.omo.proccesesData.certificates.CertificateRegular;
import cz.cvut.fel.omo.proccesesData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.sendable.Product;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.storage.StorageStrategy;
import cz.cvut.fel.omo.transactions.*;

import java.util.Optional;
import java.util.logging.Level;

public abstract class Producer extends Party implements RequestManager, Observer
{
    protected ProductionInfo productionInfo;
    private final RequestReceiver receiver;
    private final ProductionStrategy productionStrategy;

    private final int observerPriority = 2;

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

    private void produce()
    {
        Optional<Consignment> newConsignmentOpt = productionStrategy.produce(storage, productionInfo);
        if (newConsignmentOpt.isPresent()) {
            Consignment newConsignment = newConsignmentOpt.get();
            SingletonLogger.getInstance().log(Level.INFO, "Producer " + this.getId() + " produced " + newConsignment.getProductType().toString() + "\n");

            CertificateRegular certificateRegular = createRegularCertificate(newConsignment);
            this.signCertificate(certificateRegular);
            addCertificate(certificateRegular, newConsignment);
        }
    }


    @Override
    public int getPriotiry()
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

    public ProductType getProducedProductType()
    {
        return productionInfo.productType();
    }
}

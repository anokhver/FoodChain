package cz.cvut.fel.omo.storage;

import cz.cvut.fel.omo.SingletonLogger;
import cz.cvut.fel.omo.comunication.MessageType;
import cz.cvut.fel.omo.comunication.Observer;
import cz.cvut.fel.omo.parties.Consumer;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.statisticData.recordsOfInfo.StorageInfo;
import cz.cvut.fel.omo.statisticData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.time.TimeManager;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.logging.Logger;

public class Storage implements Observer
{
    private final String id;
    private final int observerPriority = 5;

    private final StorageStrategy storageStrategy;
    private final List<Consignment> consignments = new ArrayList<>();
    private final SecurityReportGenerator securityReportGenerator;
    private final Party owner;
    private static final Logger logger = SingletonLogger.getInstance();

    public Storage(Party owner, StorageStrategy storageStrategy, SecurityReportGenerator securityReportGenerator)
    {
        this.owner = owner;
        id = UUID.randomUUID().toString();
        this.storageStrategy = storageStrategy;
        this.securityReportGenerator = securityReportGenerator;

        TimeManager.getInstance().addObserver(this);

    }

    public void addConsignment(Consignment consignment)
    {
        storageStrategy.adjustExpirationDate(consignment);
        //creating regular certificate for the consignment
        owner.createRegularCertificate(owner.getId(), consignment);
        consignments.add(consignment);
    }

    public Consignment getSuitableConsignment(ProductType productType, int quantity)
    {
        List<Consignment> consignmentsCopy = new ArrayList<>(consignments);
        for (Consignment cons : consignmentsCopy) {
            if (!cons.getProductType().equals(productType))
            {
                continue;
            }
            if (cons.getQuantity() < quantity)
            {
                continue;
            }
            if (cons.isReserved())
            {
                securityReportGenerator.reportPartyDoubleSpendingAttempt(owner);
                continue;
            }
            if (cons.getQuantity() == quantity)
            {
                cons.reserve();
                return cons;
            }

            Consignment splittedConsignment = cons.split(quantity);
            owner.createSplitCertificate(owner.getId(), cons, splittedConsignment);
            addConsignment(splittedConsignment);
            splittedConsignment.reserve();
            return splittedConsignment;
        }
        return null;
    }

    public StorageInfo generateStorageInfo()
    {
        return new StorageInfo(id, storageStrategy.getStorageType(), storageStrategy.getTemperature(),
                storageStrategy.getHumidity(), storageStrategy.getVentilation());
    }

    /***
     * Removes expired consignments from storage
     * @param consignments list of consignments in storage
     */
    private void trowAwayExpired(List<Consignment> consignments) {
        consignments.removeIf(consignment -> {
            if (owner instanceof Consumer)
                return false;
            boolean isExpired = TimeManager.getInstance().getCurrentTime() - consignment.getCreationTick() >= consignment.getDaysToExpire();
            if (isExpired) {

                logger.info("\nThrowing away expired consignment: " + consignment.getId()
                        + "\nProduct type: " + consignment.getProductType()
                        +"\nBy: " + owner.getPartyType().toString() + " " + owner.getId() + "\n");

            }
            return isExpired;
        });
    }
    public void removeConsignment(Consignment consignment)
    {
        consignments.remove(consignment);
    }

    public List<Consignment> getAllConsignments()
    {
        return consignments;
    }

    public String getId()
    {
        return id;
    }

    @Override
    public int getPriority()
    {
        return observerPriority;
    }

    public StorageType getStorageType()
    {
        return storageStrategy.getStorageType();
    }
    @Override
    public void OnNotified(Object sender, MessageType type, Object data)
    {
        if (type == MessageType.Tick)
        {
            trowAwayExpired(consignments);
        }
    }
}

package cz.cvut.fel.omo.storage;

import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.proccesesData.certificates.CertificateSplit;
import cz.cvut.fel.omo.proccesesData.certificates.StorageInfo;
import cz.cvut.fel.omo.proccesesData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.sendable.ProductType;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Storage
{
    private final String id;

    private final StorageStrategy storageStrategy;
    private List<Consignment> consignments = new ArrayList<>();
    private final SecurityReportGenerator securityReportGenerator;
    private final Party owner;

    public Storage(Party owner, StorageStrategy storageStrategy, SecurityReportGenerator securityReportGenerator)
    {
        this.owner = owner;
        id = UUID.randomUUID().toString();
        this.storageStrategy = storageStrategy;
        this.securityReportGenerator = securityReportGenerator;
    }

    public void addConsignment(Consignment consignment)
    {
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
            CertificateSplit splitCertificate = owner.createSplitCertificate(owner.getId(), cons, splittedConsignment);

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

    public boolean removeConsignment(Consignment consignment)
    {
        return consignments.remove(consignment);
    }

    public List<Consignment> getAllConsignments()
    {
        return consignments;
    }

    public String getId()
    {
        return id;
    }
}

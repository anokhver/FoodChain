package cz.cvut.fel.omo.parties.processing;

import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.time.TimeManager;

public class ProcessingStrategyImpl implements ProcessingStrategy
{
    @Override
    public Consignment process(Consignment initial, ProcessingInfo processingInfo)
    {
        if (initial.getProductType()!= processingInfo.initialProduct())
            return null;
        Consignment newConsignment = new Consignment(processingInfo.resultingProduct(), initial.getQuantity(), TimeManager.getInstance().getCurrentTime(),processingInfo.daysToExpire());
        for (var certificate : initial.getCertificates())
        {
            newConsignment.addCertificate(certificate.getSignature(), certificate);
        }

        return newConsignment;
    }

    @Override
    public ProductType getInitialProductType()
    {
        return ProductType.Wheat;
    }

    @Override
    public ProductType getResultingProductType()
    {
        return ProductType.Flour;
    }
}

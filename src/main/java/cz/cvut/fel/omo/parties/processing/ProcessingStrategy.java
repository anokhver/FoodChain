package cz.cvut.fel.omo.parties.processing;

import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.sendable.ProductType;

public interface ProcessingStrategy
{
    public Consignment process(Consignment initial, ProcessingInfo processingInfo);

    public ProductType getInitialProductType();

    public ProductType getResultingProductType();
}

package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.sendable.ProductType;

public interface ProcessingStrategy
{
    public void process(Consignment initial);

    public ProductType getInitialProductType();

    public ProductType getResultingProductType();
}

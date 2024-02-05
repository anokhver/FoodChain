package cz.cvut.fel.omo.parties.processing;

import cz.cvut.fel.omo.sendable.Consignment;

public interface ProcessingStrategy
{
    public Consignment process(Consignment initial, ProcessingInfo processingInfo);

}

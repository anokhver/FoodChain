package cz.cvut.fel.omo.parties.processing;

import cz.cvut.fel.omo.sendable.Consignment;


/***
 * Interface for processing strategies
 */
public interface ProcessingStrategy
{
    Consignment process(Consignment initial, ProcessingInfo processingInfo);

}

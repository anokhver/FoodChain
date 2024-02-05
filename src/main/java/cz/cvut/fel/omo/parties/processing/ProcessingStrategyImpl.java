package cz.cvut.fel.omo.parties.processing;

import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.time.TimeManager;

/***
 * Class that holds information about processing of products
 */
public class ProcessingStrategyImpl implements ProcessingStrategy
{


    /***
     * Method that processes consignment
     * @param initial product to be processed
     * @param processingInfo information about processing
     * @return newly created consignment
     */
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

}

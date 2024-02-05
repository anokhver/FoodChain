package cz.cvut.fel.omo.factories;

import cz.cvut.fel.omo.parties.Consumer;
import cz.cvut.fel.omo.parties.Seller;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.processing.Processor;
import cz.cvut.fel.omo.parties.productionStrategies.Producer;

public interface AbstractPartyFactory
{
    Producer createProducer();
    Processor createProcessor();
    Seller createSeller();

    Consumer createConsumer();


}

package cz.cvut.fel.omo.transactions;

import cz.cvut.fel.omo.Product;
import cz.cvut.fel.omo.parties.interfaces.Party;

public record Request(Party sender, Product product, int quantity, int maxDuration, int currentDuration,int price) {


}

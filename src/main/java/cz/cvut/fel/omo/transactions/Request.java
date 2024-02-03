package cz.cvut.fel.omo.transactions;

import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.parties.interfaces.Party;

public record Request(Party sender, ProductType productType, int quantity, int maxDuration, int currentDuration, int price) {}

package cz.cvut.fel.omo.transactions.recordsEnums;

import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.parties.interfaces.Party;

public record Request(Party sender, ProductType productType, int quantity, int price) {}

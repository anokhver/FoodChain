package cz.cvut.fel.omo.transactions;
import cz.cvut.fel.omo.sendable.Consignment;

public record TransactionData(Consignment consignment, int price)
{
}

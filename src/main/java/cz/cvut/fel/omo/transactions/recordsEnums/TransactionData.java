package cz.cvut.fel.omo.transactions.recordsEnums;
import cz.cvut.fel.omo.sendable.Product;

public record TransactionData(Product product, Integer price)
{
}

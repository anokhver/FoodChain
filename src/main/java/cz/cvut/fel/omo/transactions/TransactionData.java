package cz.cvut.fel.omo.transactions;
import cz.cvut.fel.omo.food.Consignment;
import cz.cvut.fel.omo.food.ProductType;
public record TransactionData(Consignment consignment, int price)
{
}

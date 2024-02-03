package cz.cvut.fel.omo.transactions;
import cz.cvut.fel.omo.food.Product;

public record TransactionData(Product product, Integer price)
{
}

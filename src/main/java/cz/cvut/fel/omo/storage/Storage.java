package cz.cvut.fel.omo.storage;

import cz.cvut.fel.omo.food.FoodProduct;

import java.util.HashMap;
import java.util.Map;

public class Storage
{
    private StorageStrategy storageStrategy;
    private Map<FoodProduct, Integer> productsQuantities = new HashMap<>();
    public int getProductQuantity(FoodProduct product)
    {
        if (!productsQuantities.containsKey(product))
            return 0;
        return productsQuantities.get(product);
    }
    public Storage(StorageStrategy storageStrategy)
    {
        this.storageStrategy = storageStrategy;
    }
}

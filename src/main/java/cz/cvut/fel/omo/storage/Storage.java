package cz.cvut.fel.omo.storage;

import cz.cvut.fel.omo.food.Consignment;
import cz.cvut.fel.omo.food.ProductType;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Storage
{
    private final String id;

    private StorageStrategy storageStrategy;
    private List<Consignment> consignments = new ArrayList<>();

    public Storage(StorageStrategy storageStrategy)
    {
        id = UUID.randomUUID().toString();
        this.storageStrategy = storageStrategy;
    }

    public void addConsignment(Consignment consignment)
    {
        consignments.add(consignment);
    }

    public boolean hasEnoughProduct(ProductType productType, int quantity)
    {
        for (Consignment cons : consignments)
        {
            if (cons.getFoodType().equals(productType) && cons.getQuantity() >= quantity)
            {
                return true;
            }
        }
        return false;
    }

}

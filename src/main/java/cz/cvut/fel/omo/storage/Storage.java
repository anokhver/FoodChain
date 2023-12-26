package cz.cvut.fel.omo.storage;

import cz.cvut.fel.omo.food.Consignment;
import cz.cvut.fel.omo.food.ProductType;

import java.util.ArrayList;
import java.util.List;

public class Storage
{
    private StorageStrategy storageStrategy;
    private List<Consignment> consignments = new ArrayList<>();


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
    public Storage(StorageStrategy storageStrategy)
    {
        this.storageStrategy = storageStrategy;
    }
}

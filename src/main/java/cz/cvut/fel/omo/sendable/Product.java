package cz.cvut.fel.omo.sendable;

import java.util.UUID;

//represents base class of money or food product
public abstract class Product
{
    protected int quantity;
    private final String id;

    protected Product() {
        id = UUID.randomUUID().toString();
    }


}

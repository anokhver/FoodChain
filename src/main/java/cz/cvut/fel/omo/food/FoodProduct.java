package cz.cvut.fel.omo.food;

import cz.cvut.fel.omo.Product;
import cz.cvut.fel.omo.transactions.ChannelManager;
import cz.cvut.fel.omo.transactions.ChannelType;

import java.util.List;

public abstract class FoodProduct extends Product
{
    protected ChannelType type;
    private State currentState;
    private List<Certificate> certificates;

    public ChannelType getChannelType() { return type; }

    //TODO: represent different product maybe not like classes but some enums or something
}

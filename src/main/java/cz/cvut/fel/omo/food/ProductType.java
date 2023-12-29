package cz.cvut.fel.omo.food;

import cz.cvut.fel.omo.transactions.ChannelType;

public enum ProductType
{
    Wheat(ChannelType.Grain),
    Pork(ChannelType.Meat),
    Flour(ChannelType.Grain),
    Money(ChannelType.Money);

    private ChannelType channelType;

    ProductType(ChannelType channelType)
    {
        this.channelType = channelType;
    }

    public ChannelType getChannelType()
    {
        return channelType;
    }
}

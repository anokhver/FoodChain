package cz.cvut.fel.omo.sendable;

import cz.cvut.fel.omo.transactions.ChannelType;

public enum ProductType
{
    Wheat(ChannelType.Grain),
    Pork(ChannelType.Meat),
    Flour(ChannelType.Grain),
    Tomato(ChannelType.Vegetables),
    Milk(ChannelType.Dairy),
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

    @Override
    public String toString() {
        return switch (this) {
            case Wheat -> "Wheat";
            case Pork -> "Pork";
            case Flour -> "Flour";
            case Money -> "Money";
            default -> throw new IllegalArgumentException();
        };
    }
}

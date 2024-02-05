package cz.cvut.fel.omo.sendable;

import cz.cvut.fel.omo.transactions.recordsEnums.ChannelType;

/**
 * Enum representing types of products that can be sent.
 */
public enum ProductType
{
    Wheat(ChannelType.Grain),
    Flour(ChannelType.Grain),
    Pork(ChannelType.Meat),
    Tomato(ChannelType.Vegetables),
    Ketchup(ChannelType.Vegetables),
    Milk(ChannelType.Dairy),
    Cheese(ChannelType.Dairy),
    Money(ChannelType.Money);

    private final ChannelType channelType;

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
            case Tomato -> "Tomato";
            case Ketchup -> "Ketchup";
            case Milk -> "Milk";
            case Cheese -> "Cheese";
            default -> throw new IllegalArgumentException();
        };
    }
}

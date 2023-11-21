package cz.cvut.fel.omo.transactions;

public record TransactionData(ChannelType channelType, int quantity, int duration, int price)
{
}

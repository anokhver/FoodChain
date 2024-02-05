package cz.cvut.fel.omo.transactions;

import cz.cvut.fel.omo.transactions.recordsEnums.ChannelType;

import java.util.HashMap;
import java.util.Set;

public class ChannelManager
{
    private static final ChannelManager instance = new ChannelManager();
    private final HashMap<ChannelType, Channel> typeChannelHashMap = new HashMap<>();
    private ChannelManager() {}

    public static ChannelManager getInstance()
    {
        return instance;
    }

    public Channel getChannelOfType(ChannelType type)
    {
        if (typeChannelHashMap.containsKey(type))
        {
            return typeChannelHashMap.get(type);
        }
        Channel channel;
        if (type.equals(ChannelType.Money))
        {
            channel = new MoneyChannel();
        }
        else
        {
            channel = new Channel(type);
        }

        typeChannelHashMap.put(type, channel);
        return channel;
    }

    public Set<ChannelType> getAllChannelTypes()
    {
        return typeChannelHashMap.keySet();
    }

}

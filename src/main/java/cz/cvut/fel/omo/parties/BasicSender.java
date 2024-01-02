package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.SingletonLogger;
import cz.cvut.fel.omo.parties.interfaces.RequestSender;
import cz.cvut.fel.omo.transactions.*;

import java.util.logging.Level;

public class BasicSender implements RequestSender
{
    @Override
    public Transaction sendRequest(Request request)
    {
        ChannelType type = request.productType().getChannelType();
        Channel channel = ChannelManager.getInstance().getChannelOfType(type);
        return channel.receiveRequest(request);
    }
}

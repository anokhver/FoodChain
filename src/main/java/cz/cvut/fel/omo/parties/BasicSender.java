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
        SingletonLogger.getInstance().log(Level.INFO, "Was send request on " + request.productType().toString());

        ChannelType type = request.productType().getChannelType();
        Channel channel = ChannelManager.getInstance().getChannelOfType(type);
        return channel.receiveRequest(request);
    }
}

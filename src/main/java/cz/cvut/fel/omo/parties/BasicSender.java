package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.food.FoodProduct;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.interfaces.RequestSender;
import cz.cvut.fel.omo.transactions.*;

public class BasicSender implements RequestSender
{
    @Override
    public Transaction sendRequest(Request request)
    {
        ChannelType type = ((FoodProduct) request.product()).getChannelType();
        Channel channel = ChannelManager.getInstance().getChannelOfType(type);
        return channel.receiveRequest(request);
    }
}

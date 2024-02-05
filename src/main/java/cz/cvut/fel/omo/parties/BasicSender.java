package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.parties.interfaces.RequestSender;
import cz.cvut.fel.omo.transactions.*;
import cz.cvut.fel.omo.transactions.recordsEnums.ChannelType;
import cz.cvut.fel.omo.transactions.recordsEnums.Request;

public class BasicSender implements RequestSender
{
    @Override
    public Transaction sendRequest(Request request)
    {
        if (request.sender().getMoney() < request.price())
        {
            return null;
        }
        request.sender().reserveMoney(request.price());
        ChannelType type = request.productType().getChannelType();
        Channel channel = ChannelManager.getInstance().getChannelOfType(type);
        Transaction requestResult =  channel.receiveRequest(request);
        if (requestResult==null)
        {
            request.sender().unreserveMoney(request.price());
        }
        return requestResult;
    }
}

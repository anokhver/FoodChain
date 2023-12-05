package cz.cvut.fel.omo.comunication;

import cz.cvut.fel.omo.time.MessageType;

public interface Observer
{
    public void OnNotified(Object sender, MessageType type, Object data);
}

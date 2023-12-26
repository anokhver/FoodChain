package cz.cvut.fel.omo.comunication;

public interface Observer
{
    public void OnNotified(Object sender, MessageType type, Object data);
}

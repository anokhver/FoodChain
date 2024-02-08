package cz.cvut.fel.omo.comunication;

public interface Observer
{
    int getPriority();
    void OnNotified(Object sender, MessageType type, Object data);
}

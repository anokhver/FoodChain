package cz.cvut.fel.omo.comunication;

public interface Observer
{
    int getPriotiry();
    void OnNotified(Object sender, MessageType type, Object data);
}

package cz.cvut.fel.omo.comunication;

public interface Observer
{
    public int getPriotiry();
    public void OnNotified(Object sender, MessageType type, Object data);
}

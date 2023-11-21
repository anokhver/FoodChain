package cz.cvut.fel.omo;

public interface Observer
{
    public void OnNotified(Object sender, MessageType type, Object data);
}

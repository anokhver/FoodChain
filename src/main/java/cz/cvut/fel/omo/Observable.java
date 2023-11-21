package cz.cvut.fel.omo;

public interface Observable
{
    public void addObserver(Observer observer);
    public void removeObserver(Observer observer);
    public void notify(Object sender, MessageType type, Object data);
}

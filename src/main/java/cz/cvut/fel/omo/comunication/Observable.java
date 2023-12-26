package cz.cvut.fel.omo.comunication;

import cz.cvut.fel.omo.time.MessageType;

public interface Observable
{
    public void addObserver(Observer observer);
    public void removeObserver(Observer observer);
    public void notifyObservers(Object sender, MessageType type, Object data);
}

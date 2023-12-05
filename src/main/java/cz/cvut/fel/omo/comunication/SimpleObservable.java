package cz.cvut.fel.omo.comunication;

import cz.cvut.fel.omo.time.MessageType;

import java.util.ArrayList;
import java.util.List;

public class SimpleObservable implements Observable
{
    private List<Observer> observers = new ArrayList<>();
    @Override
    public void addObserver(Observer observer)
    {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer)
    {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(Object sender, MessageType type, Object data)
    {
        for (var observer : observers)
        {
            observer.OnNotified(sender, type, data);
        }
    }
}

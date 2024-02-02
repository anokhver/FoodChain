package cz.cvut.fel.omo.comunication;
import cz.cvut.fel.omo.parties.Consumer;
import cz.cvut.fel.omo.parties.Producer;

import java.util.ArrayList;
import java.util.List;
public class TimeManagerObservable implements Observable
{
    List<Observer> producers = new ArrayList<>();
    List<Observer> consumers = new ArrayList();

    @Override
    public void addObserver(Observer observer)
    {
        if (observer instanceof Producer)
        {
            producers.add(observer);
        }
        if (observer instanceof Consumer)
        {
            consumers.add(observer);
        }
    }

    @Override
    public void removeObserver(Observer observer)
    {
        if (observer instanceof Producer)
        {
            producers.remove(observer);
        }
        if (observer instanceof Consumer)
        {
            consumers.remove(observer);
        }
    }

    @Override
    public void notifyObservers(Object sender, MessageType type, Object data)
    {
        for (var observer : producers)
        {
            observer.OnNotified(sender,type,data);
        }
        for (var observer : consumers)
        {
            observer.OnNotified(sender,type, data);
        }
    }
}

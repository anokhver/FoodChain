package cz.cvut.fel.omo.comunication;
import cz.cvut.fel.omo.parties.Consumer;
import cz.cvut.fel.omo.parties.Producer;

import java.util.ArrayList;
import java.util.List;
public class TimeManagerObservable implements Observable
{
    List<Observer> producers = new ArrayList<>();
    List<Observer> consumers = new ArrayList();
    List<Observer> otherObservers = new ArrayList();

    @Override
    public void addObserver(Observer observer)
    {
        if (observer instanceof Producer)
        {
            producers.add(observer);
        }
        else if (observer instanceof Consumer)
        {
            consumers.add(observer);
        }
        else
        {
            otherObservers.add(observer);
        }


    }

    @Override
    public void removeObserver(Observer observer)
    {
        if (observer instanceof Producer)
        {
            producers.remove(observer);
        }
        else if (observer instanceof Consumer)
        {
            consumers.remove(observer);
        }
        else
        {
            otherObservers.remove(observer);
        }
    }

    @Override
    public void notifyObservers(Object sender, MessageType type, Object data)
    {
        for (var observer : producers)
        {
            observer.OnNotified(sender,type,data);
        }
        List<Observer> otherObserversCopy = new ArrayList<>(otherObservers); // Other observers are mostly transactions and they might change the content
        for (var observer : otherObserversCopy)                              // of the collection which is not allowed so we create a copy to iterate over it
        {
            observer.OnNotified(sender,type, data);
        }
        for (var observer : consumers)
        {
            observer.OnNotified(sender,type, data);
        }

    }
}

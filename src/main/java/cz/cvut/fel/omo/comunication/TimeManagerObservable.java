package cz.cvut.fel.omo.comunication;
import cz.cvut.fel.omo.parties.Consumer;
import cz.cvut.fel.omo.parties.Producer;

import java.util.ArrayList;
import java.util.List;
public class TimeManagerObservable implements Observable
{
    List<Observer> observers = new ArrayList<>();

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
        List<Observer> observersCopy = new ArrayList<>(observers);
        observersCopy.sort((x,y)->Integer.compare(x.getPriotiry(), y.getPriotiry()));
        for (var observer : observersCopy)
        {
            observer.OnNotified(sender,type,data);
        }
    }
}

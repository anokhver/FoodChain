package cz.cvut.fel.omo.comunication;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


public class TimeManagerObservable implements Observable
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
        List<Observer> observersCopy = new ArrayList<>(observers);
        observersCopy.sort(Comparator.comparingInt(Observer::getPriority));
        for (var observer : observersCopy)
        {
            observer.OnNotified(sender,type,data);
        }
    }
}

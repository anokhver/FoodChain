package cz.cvut.fel.omo.time;

import cz.cvut.fel.omo.comunication.MessageType;
import cz.cvut.fel.omo.comunication.Observable;
import cz.cvut.fel.omo.comunication.Observer;
import cz.cvut.fel.omo.comunication.SimpleObservable;

import java.util.Timer;
import java.util.TimerTask;

public class TimeManager implements Observable
{
    private SimpleObservable observable = new SimpleObservable();
    private Timer timer = new Timer();
    private int delay;
    private int period;
    public TimeManager(int delay, int period)
    {
        this.delay=delay;
        this.period=period;
        tick();
    }

    private void tick()
    {
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run()
            {
                notifyObservers(this, MessageType.Tick, null);
            }
        }, delay, period);
    }
    @Override
    public void addObserver(Observer observer)
    {
        observable.addObserver(observer);
    }

    @Override
    public void removeObserver(Observer observer)
    {
        observable.removeObserver(observer);
    }

    @Override
    public void notifyObservers(Object sender, MessageType type, Object data)
    {
        observable.notifyObservers(sender,type,data);
    }

}

package cz.cvut.fel.omo.time;

import cz.cvut.fel.omo.comunication.*;

import java.util.Timer;
import java.util.TimerTask;

public class TimeManager implements Observable
{
    private static final TimeManager instance = new TimeManager();
    private Observable observable = new TimeManagerObservable();
    private Timer timer = new Timer();
    private int delay = 1;  //
    private int period = 1; //Get those values from config

    private int time = 0;
    private TimeManager()
    {
        tick();
    }

    public int getCurrentTime()
    {
        return time;
    }
    public static TimeManager getInstance()
    {
        return instance;
    }


    private void tick()
    {
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run()
            {
                time++;
                notifyObservers(this, MessageType.Tick, time);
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

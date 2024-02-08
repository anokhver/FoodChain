package cz.cvut.fel.omo.time;

import cz.cvut.fel.omo.SingletonLogger;
import cz.cvut.fel.omo.comunication.*;

import java.util.Timer;
import java.util.TimerTask;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * TimeManager is a singleton class that is responsible for managing time in the system.
 * It is an observable class that notifies all observers about the time change.
 */
public class TimeManager implements Observable
{
    private static final TimeManager instance = new TimeManager();
    private final Observable observable = new TimeManagerObservable();
    private final Timer timer = new Timer();
    private final int delay = 1000;
    private final int period = 1000;
    private static final Logger logger = SingletonLogger.getInstance();

    private int time = 0;
    private TimeManager()
    {
        tick();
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
        logger.log(Level.INFO, "Current manager time: " + time);
        observable.notifyObservers(sender,type,data);
    }

    public void cancel()
    {
        timer.cancel();
    }

    public int getCurrentTime()
    {
        return time;
    }

}

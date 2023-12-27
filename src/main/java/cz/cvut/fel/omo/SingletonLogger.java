package cz.cvut.fel.omo;

import java.util.logging.Level;
import java.util.logging.Logger;

public class SingletonLogger {
    private static final Logger INSTANCE = Logger.getLogger(SingletonLogger.class.getName());

    private SingletonLogger() {}

    public static Logger getInstance() {
        return INSTANCE;
    }

    public void log(Level level, String msg) {
        INSTANCE.log(level, msg);
    }
}

package cz.cvut.fel.omo;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SingletonLogger {
    private static final Logger INSTANCE = Logger.getLogger(SingletonLogger.class.getName());

    private SingletonLogger() {
        try {
            FileHandler fileHandler = new FileHandler("log/foodChain.log");
            INSTANCE.addHandler(fileHandler);
        } catch (IOException e) {
            e.printStackTrace(); // handle the exception according to your needs
        }
    }

    public static Logger getInstance() {
        return INSTANCE;
    }

    public void log(Level level, String msg) {
        INSTANCE.log(level, msg);
    }
}

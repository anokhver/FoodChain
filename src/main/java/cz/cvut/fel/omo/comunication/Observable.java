package cz.cvut.fel.omo.comunication;


/**
 * Interface for observable objects
 */
public interface Observable
{
    /**
     * Adds observer to the list of observers
     * @param observer observer to be added
     */
    void addObserver(Observer observer);

    /**
     * Removes observer from the list of observers
     * @param observer observer to be removed
     */
     void removeObserver(Observer observer);

    /**
     * Notifies all observers in the system
     * @param sender object that sends the message
     * @param type type of the message
     * @param data data of the message
     */
     void notifyObservers(Object sender, MessageType type, Object data);
}

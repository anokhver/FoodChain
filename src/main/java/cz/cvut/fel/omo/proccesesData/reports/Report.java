package cz.cvut.fel.omo.proccesesData.reports;

import cz.cvut.fel.omo.proccesesData.Singable;


/***
 * Storage for information
 * about all the process that have been executed in the system.
 * Is generated in the form of a report (text file).
 */
public abstract class Report extends Singable {
    public Report() {
        super(0);
    }
}

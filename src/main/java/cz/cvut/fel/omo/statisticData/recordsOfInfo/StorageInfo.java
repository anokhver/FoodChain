package cz.cvut.fel.omo.statisticData.recordsOfInfo;

import cz.cvut.fel.omo.storage.StorageType;

import java.io.FileWriter;
import java.io.IOException;

/**
 * StorageInfo is a record class that holds information about storage.
 */
public record StorageInfo (String storageId, StorageType storageType, int temperature, int humidity, int ventilation){

    /**
     * Prints storage information to the output.
     * @param output output to write to
     * @throws IOException if an I/O error occurs
     */
    public void printStorageInfo(FileWriter output) throws IOException
    {
        output.write(String.format("| Storage ID:        %s%n", storageId));
        output.write(String.format("| Storage Type:      %s%n", storageType.toString()));
        output.write(String.format("| Temperature:       %d%n", temperature));
        output.write(String.format("| Humidity:          %d%n", humidity));
        output.write(String.format("| Ventilation:       %d%n", ventilation));
    }
}

package cz.cvut.fel.omo.proccesesData.certificates;

import cz.cvut.fel.omo.storage.StorageType;

import java.io.FileWriter;
import java.io.IOException;

public record StorageInfo (String storageId, StorageType storageType, int temperature, int humidity, int ventilation){

    public void printStorageInfo(FileWriter output) throws IOException
    {
        output.write(String.format("| Storage ID:        %s%n", storageId));
        output.write(String.format("| Storage Type:      %s%n", storageType.toString()));
        output.write(String.format("| Temperature:       %d%n", temperature));
        output.write(String.format("| Humidity:          %d%n", humidity));
        output.write(String.format("| Ventilation:       %d%n", ventilation));
    }
}

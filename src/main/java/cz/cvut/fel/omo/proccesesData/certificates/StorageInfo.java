package cz.cvut.fel.omo.proccesesData.certificates;

import cz.cvut.fel.omo.storage.StorageType;

import java.io.PrintStream;

public record StorageInfo (String storageId, StorageType storageType, int temperature, int humidity, int ventilation){

    public void printStorageInfo(PrintStream output) {
        output.printf("| Storage ID:        %s%n", storageId);
        output.printf("| Storage Type:      %s%n", storageType.toString());
        output.printf("| Temperature:       %d%n", temperature);
        output.printf("| Humidity:          %d%n", humidity);
        output.printf("| Ventilation:       %d%n", ventilation);
    }
}

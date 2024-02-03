package cz.cvut.fel.omo.proccesesData.certificates;

import cz.cvut.fel.omo.storage.StorageType;

import java.io.PrintStream;

public class StorageInfo {

    private final String storageId;
    private final StorageType storageType;
    private final int temperature;
    private final int humidity;
    private final int ventilation;


    public StorageInfo(String storageId, StorageType storageType, int temperature, int humidity, int ventilation) {
        this.storageId = storageId;
        this.storageType = storageType;
        this.temperature = temperature;
        this.humidity = humidity;
        this.ventilation = ventilation;
    }


    public String getStorageId() {
        return storageId;
    }


    public void printStorageInfo(PrintStream output) {
        output.printf("| Storage ID:        %s%n", storageId);
        output.printf("| Storage Type:      %s%n", storageType.toString());
        output.printf("| Temperature:       %d%n", temperature);
        output.printf("| Humidity:          %d%n", humidity);
        output.printf("| Ventilation:       %d%n", ventilation);
    }
}

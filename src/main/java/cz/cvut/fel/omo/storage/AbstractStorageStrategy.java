package cz.cvut.fel.omo.storage;

import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.time.TimeManager;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;


public abstract class AbstractStorageStrategy implements StorageStrategy {
    protected int temperature;
    protected int humidity;
    protected int expirationTimeDiffer;
    protected int ventilation;
    protected StorageType storageType;

    /***
     * Constructor for the storage strategy
     * @param storageType type of the storage strategy
     * @param configName name of the configuration file
     */
    public AbstractStorageStrategy(StorageType storageType, String configName) {
        this.storageType = storageType;
        JSONObject jsonConfig = loadJsonConfig(configName, storageType);

        this.temperature = jsonConfig.getInt("temperature");
        this.humidity = jsonConfig.getInt("humidity");
        this.expirationTimeDiffer = jsonConfig.getInt("expirationTimeDiffer");
        this.ventilation = jsonConfig.getInt("ventilation");
    }

    /***
     * Load the configuration for the storage strategy
     * @param filePath path to the configuration file
     * @param storageType type of the storage strategy
     * @return JSONObject with the configuration
     */
    private JSONObject loadJsonConfig(String filePath, StorageType storageType) {
        try {
            String content = new String(Files.readAllBytes(Paths.get("configs" + File.separator + filePath)));
            JSONObject jsonContent = new JSONObject(content);
            JSONArray storageStrategies = jsonContent.getJSONArray("storageStrategies");

            for (int i = 0; i < storageStrategies.length(); i++) {
                JSONObject strategy = storageStrategies.getJSONObject(i);
                if (StorageType.valueOf(strategy.getString("strategyType")) == storageType) {
                    return strategy;
                }
            }

            throw new IllegalArgumentException("No configuration found for storage type: " + storageType);
        } catch (IOException e) {
            e.printStackTrace();
            return new JSONObject();
        }
    }

    @Override
    public void adjustExpirationDate(Consignment consignment) {
        consignment.changeExpirationDate(expirationTimeDiffer);
    }


    //TODO fix sometimes does not remove expired consignments
    @Override
    public void trowAwayExpired(List<Consignment> consignments) {
        consignments.removeIf(consignment -> TimeManager.getInstance().getCurrentTime() - consignment.getCreationTick() >= consignment.getDaysToExpire());
    }

    @Override
    public int getHumidity() {
        return humidity;
    }

    public int getVentilation() {
        return ventilation;
    }
    public int getTemperature() {
        return temperature;
    }

    public int getExpirationTimeDiffer() {
        return expirationTimeDiffer;
    }

    public StorageType getStorageType() {
        return storageType;
    }
}
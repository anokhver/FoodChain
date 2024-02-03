package cz.cvut.fel.omo.parties.interfaces;

import cz.cvut.fel.omo.proccesesData.CustomPublicKey;
import cz.cvut.fel.omo.proccesesData.certificates.Certificate;
import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.storage.Storage;
import cz.cvut.fel.omo.storage.StorageStrategy;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Date;
import java.util.EnumSet;
import java.util.UUID;

public abstract class Party {
    //TODO what should be protected and what should be private that is the question :(
    protected final Storage storage;
    private final String id;
    protected final PartyType partyType;
    protected final EnumSet<PartyType> allowRequestAccept;

    private final CustomPublicKey publicKey;

    protected Party(PartyType newType, String configName, StorageStrategy storageStrategy) {
        id = UUID.randomUUID().toString();
        publicKey = new CustomPublicKey();

        JSONObject jsonConfig = loadJsonConfig(configName);
        this.allowRequestAccept = loadAllowedPartyTypes(jsonConfig);
        this.partyType = newType;
        storage = new Storage(storageStrategy);
    }

    private JSONObject loadJsonConfig(String filePath) {
        try {
            String content = new String(Files.readAllBytes(Paths.get("configs" + File.separator + filePath)));
            return new JSONObject(content);
        } catch (IOException e) {
            e.printStackTrace();
            return new JSONObject();
        }
    }

    private EnumSet<PartyType> loadAllowedPartyTypes(JSONObject jsonConfig) {
        if (jsonConfig.has("allowedPartyTypes")) {
            JSONArray jsonArray = jsonConfig.getJSONArray("allowedPartyTypes");
            EnumSet<PartyType> allowedPartyTypes = EnumSet.noneOf(PartyType.class);

            for (int i = 0; i < jsonArray.length(); i++) {
                String partyTypeString = jsonArray.getString(i);
                PartyType partyType = PartyType.valueOf(partyTypeString);
                allowedPartyTypes.add(partyType);
            }

            return allowedPartyTypes;
        } else {
            return EnumSet.noneOf(PartyType.class);
        }
    }


    /***
     * Create certificate for the product
     */
    protected Certificate createCertificate(Consignment consignment) {

        //TODO dates
        return new Certificate(id, consignment.getId(), new Date(), new Date(),
               consignment.getFoodType(), partyType, storage.generateStorageInfo());

    }

    //TODO signature
    protected boolean signCertificate(Certificate certificate) {
        return certificate.getSigned(publicKey);
    }

    public Boolean canAccept(PartyType type) {
        return this.allowRequestAccept.contains(type);
    }

    public void receiveProduct(Consignment consignment) {
        storage.addConsignment(consignment);
    }

    public void giveProduct(Consignment consignment) {
        storage.removeConsignment(consignment);
    }

    public PartyType getPartyType() {
        return partyType;
    }

    public Storage getStorage() {
        return storage;
    }
}

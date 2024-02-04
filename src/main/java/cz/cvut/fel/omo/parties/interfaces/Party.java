package cz.cvut.fel.omo.parties.interfaces;

import cz.cvut.fel.omo.proccesesData.CustomPublicKey;
import cz.cvut.fel.omo.proccesesData.certificates.Certificate;
import cz.cvut.fel.omo.proccesesData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.storage.Storage;
import cz.cvut.fel.omo.storage.StorageStrategy;
import org.json.JSONArray;
import org.json.JSONObject;
import cz.cvut.fel.omo.sendable.Product;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Date;
import java.util.EnumSet;
import java.util.UUID;

public abstract class Party
{
    //TODO what should be protected and what should be private that is the question :(
    protected final Storage storage;
    protected final int priceDifference = 2;  //Difference in price when reselling product
    protected int money;
    protected int reservedMoney = 0;
    private final String id;
    protected final PartyType partyType;
    protected final EnumSet<PartyType> allowRequestAccept;
    private final CustomPublicKey publicKey;

    protected Party(PartyType newType, String configName, StorageStrategy storageStrategy, int money, SecurityReportGenerator securityReportGenerator)
    {
        id = UUID.randomUUID().toString();
        publicKey = new CustomPublicKey();

        JSONObject jsonConfig = loadJsonConfig(configName);
        this.allowRequestAccept = loadAllowedPartyTypes(jsonConfig);
        this.partyType = newType;
        storage = new Storage(this, storageStrategy, securityReportGenerator);
        this.money = money;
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
               consignment.getProductType(), partyType, storage.generateStorageInfo());

    }

    //TODO signature
    protected boolean signCertificate(Certificate certificate) {
        return certificate.getSigned(publicKey);
    }

    public Boolean canAccept(PartyType type) {
        return this.allowRequestAccept.contains(type);
    }

    public void receiveProduct(Product product)
    {
        if (product instanceof Consignment)
        {
            storage.addConsignment((Consignment)product);
        }
        else
        {
            money+=product.getQuantity();
        }

    }

    public void giveProduct(Product product)
    {
        if (product instanceof Consignment)
        {
            storage.removeConsignment((Consignment)product);
        }
        else
        {
            reservedMoney-=product.getQuantity();
        }
    }

    public void reserveMoney(int money)
    {
        if (this.money<money)
            throw new IllegalStateException();
        this.money-=money;
        reservedMoney+=money;
    }

    public void unreserveMoney(int money)
    {
        if (reservedMoney < money)
            throw new IllegalStateException();
        reservedMoney-=money;
        this.money+=money;
    }
    public PartyType getPartyType() {
        return partyType;
    }

    public Storage getStorage() { return storage; }

    public int getMoney() { return money; }

    public String getId() { return id; }
}

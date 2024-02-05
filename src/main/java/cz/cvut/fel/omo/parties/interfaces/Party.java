package cz.cvut.fel.omo.parties.interfaces;

import cz.cvut.fel.omo.proccesesData.CustomPublicKey;
import cz.cvut.fel.omo.proccesesData.certificates.Certificate;
import cz.cvut.fel.omo.proccesesData.certificates.CertificateRegular;
import cz.cvut.fel.omo.proccesesData.certificates.CertificateSplit;
import cz.cvut.fel.omo.proccesesData.certificates.ConsignmentInfo;
import cz.cvut.fel.omo.proccesesData.reports.PartyInfo;
import cz.cvut.fel.omo.proccesesData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.sendable.Consignment;
import cz.cvut.fel.omo.storage.Storage;
import cz.cvut.fel.omo.storage.StorageStrategy;
import cz.cvut.fel.omo.time.TimeManager;
import org.json.JSONArray;
import org.json.JSONObject;
import cz.cvut.fel.omo.sendable.Product;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

public abstract class Party
{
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
     * Create regular certificate for the product
     */
    public void createRegularCertificate(String id, Consignment consignment) {

        if(!Objects.equals(id, this.id)) {
            throw new IllegalArgumentException("Only the owner of the consignment can certificate split.");
        }

        CertificateRegular certificateRegular = new CertificateRegular
                (id, partyType, storage.generateStorageInfo(),
                consignment.generateConsignmentInfo(), priceDifference);

        signCertificate(certificateRegular);
        addCertificate(certificateRegular, consignment);
    }

    /***
     * Creates signs and adds certificate of the splitting to the product
     */
    public void createSplitCertificate(String id, Consignment consignmentOrg, Consignment consignmentSplit) {
        if(!Objects.equals(id, this.id)) {
            throw new IllegalArgumentException("Only the owner of the consignment can certificate split.");
        }

        CertificateSplit certificateSplit = new CertificateSplit(
                this.getId(),
                partyType,
                new ConsignmentInfo(consignmentOrg.getId(), consignmentOrg.getCreationTick(),
                            consignmentOrg.getDaysToExpire(), consignmentOrg.getProductType(),
                        consignmentOrg.getQuantity() + consignmentSplit.getQuantity()),
                consignmentOrg.generateConsignmentInfo(),
                consignmentSplit.generateConsignmentInfo()
        );
        signCertificate(certificateSplit);
        addCertificate(certificateSplit, consignmentSplit);
    }

    /***
     * Sign certificate
     */
    protected void signCertificate(Certificate certificate) {
        if (!certificate.getIssuerId().equals(this.id)) {
            throw new IllegalArgumentException("Only the owner of the certificate can sign it.");
        }
        certificate.getSigned(publicKey, TimeManager.getInstance().getCurrentTime());
    }

    /***
     * Add certificate to the consignment
     */
    protected void addCertificate(Certificate certificate, Consignment consignment)
    {
        if (!certificate.getIssuerId().equals(this.id)) {
            throw new IllegalArgumentException("Only the owner of the certificate can add it.");
        }
        consignment.addCertificate(publicKey, certificate);
    }

    /***
     * Receive product to its storage or money
     * (creates a certificate that indicates receiving)
     */
    public void receiveProduct(Product product)
    {
        if (product instanceof Consignment)
        {
            //adding consignment to storage
            storage.addConsignment((Consignment)product);
        }
        else
        {
            money+=product.getQuantity();
        }

    }

    /***
     * Removes product from its storage or money
     */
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

    /***
     * Reserve money for the request
     */
    public void reserveMoney(int money)
    {
        if (this.money<money)
            throw new IllegalStateException();
        this.money-=money;
        reservedMoney+=money;
    }

    /***
     * Unreserve money that are no longer needed
     */
    public void unreserveMoney(int money)
    {
        if (reservedMoney < money)
            throw new IllegalStateException();
        reservedMoney-=money;
        this.money+=money;
    }

    public PartyInfo generatePartyInfo()
    {
        List<Consignment> partiesConsignments = storage.getAllConsignments().stream().map(Consignment::copyConsignment).collect(Collectors.toList());
        return new PartyInfo(partiesConsignments, money, partyType, storage.getStorageType(), priceDifference);
    }

    public Boolean canAccept(PartyType type) {
        return this.allowRequestAccept.contains(type);
    }

    public PartyType getPartyType() {
        return partyType;
    }

    public Storage getStorage() { return storage; }

    public int getMoney() { return money; }

    public int getPriceDifference()
    {
        return priceDifference;
    }

    public String getId() { return id; }
}

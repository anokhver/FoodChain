package cz.cvut.fel.omo.proccesesData.certificates;

import cz.cvut.fel.omo.parties.interfaces.PartyType;
import cz.cvut.fel.omo.proccesesData.Singable;

import java.io.PrintStream;
import java.util.UUID;

public abstract class Certificate extends Singable {

    protected final String certificateId;
    protected final String issuerId;
    protected final PartyType partyType;

    public Certificate(int timestampCreation, String issuerId, PartyType partyType) {
        super(timestampCreation);
        this.certificateId = UUID.randomUUID().toString();
        this.issuerId = issuerId;
        this.partyType = partyType;
    }

    public String getCertificateId() {
        return certificateId;
    }

    public String getIssuerId() {
        return issuerId;
    }

    public PartyType getPartyType() {
        return partyType;
    }

    public abstract void printCertificate(PrintStream output);

}
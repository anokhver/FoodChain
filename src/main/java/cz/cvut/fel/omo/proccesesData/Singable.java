package cz.cvut.fel.omo.proccesesData;


import java.time.LocalDateTime;

public abstract class Singable {

    private boolean isSigned = false;
    private CustomPublicKey signature;
    private final int timestampCreation;
    private int timestampSignature;

    public Singable(int timestampCreation) {
        this.timestampCreation = timestampCreation;
    }

    //TODO return boolean
    public void getSigned(CustomPublicKey publicKey, int time) {
        if (isSigned) {
            throw new IllegalStateException("Already signed");
        }

        this.timestampSignature = time;
        this.signature = publicKey;
        isSigned = true;
    }


    public CustomPublicKey getSignature() {
        return signature;
    }

    public int getTimestampCreation() {
        return timestampCreation;
    }

    public int getTimestampSignature() {
        return timestampSignature;
    }

    public boolean isSigned() {
        return isSigned;
    }
}

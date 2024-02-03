package cz.cvut.fel.omo.proccesesData;


import java.time.LocalDateTime;

public abstract class Singable {

    private boolean isSigned = false;
    private CustomPublicKey signature;
    private final LocalDateTime timestampCreation;
    private LocalDateTime timestampSignature;

    public Singable() {
        this.timestampCreation = LocalDateTime.now();
    }

    //TODO return boolean
    public boolean getSigned(CustomPublicKey publicKey) {
        if (isSigned) {
            throw new IllegalStateException("Already signed");
        }

        this.timestampSignature = LocalDateTime.now();
        this.signature = publicKey;
        isSigned = true;
        return true;
    }


    public CustomPublicKey getSignature() {
        return signature;
    }

    public void setSigned(boolean signed) {
        throw new IllegalStateException("You can not just set sign");
    }

    public void setSignature(CustomPublicKey signature) {
        throw new IllegalStateException("You can not just set signature");
    }

    public LocalDateTime getTimestampCreation() {
        return timestampCreation;
    }

    public LocalDateTime getTimestampSignature() {
        return timestampSignature;
    }

    public void setTimestampSignature(LocalDateTime timestampSignature) {
        throw new IllegalStateException("You can not just set timestampSignature");
    }

    public boolean isSigned() {
        return isSigned;
    }
}

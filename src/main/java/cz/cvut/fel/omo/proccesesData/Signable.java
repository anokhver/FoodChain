package cz.cvut.fel.omo.proccesesData;


import java.time.LocalDateTime;

public abstract class Signable {

    private boolean isSigned = false;
    private CustomPublicKey signature;
    private final LocalDateTime timestamp;

    public Signable() {
        this.timestamp = LocalDateTime.now();
    }

    //TODO return boolean
    public boolean getSigned(CustomPublicKey publicKey) {
        if(isSigned)
        {
            throw new IllegalStateException("Already signed");
        }


        this.signature = publicKey;
        isSigned = true;
        return true;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Object timestamp) {
        throw new IllegalStateException("Read only");
    }

    public CustomPublicKey getSignature() {
        return signature;
    }

    public boolean isSigned() {
        return isSigned;
    }
}

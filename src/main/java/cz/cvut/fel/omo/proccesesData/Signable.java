package cz.cvut.fel.omo.proccesesData;


import cz.cvut.fel.omo.time.TimeManager;

/***
 * Class representing a signable object
 * as reports or certificates
 */
public abstract class Signable
{
    private boolean isSigned = false; //if it is signed
    private CustomPublicKey signature; //the signature of the party that signed it
    private final int timestampCreation; //the time of creation
    private int timestampSignature; //the time of signature

    public Signable() {
        this.timestampCreation = TimeManager.getInstance().getCurrentTime();
    }

    /***
     * Method to sign the object
     * @param publicKey the public key of the party that signs it
     * @param time the time of signature
     */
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

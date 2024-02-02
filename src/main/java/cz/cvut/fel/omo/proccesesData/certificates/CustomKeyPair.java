package cz.cvut.fel.omo.proccesesData.certificates;

public class CustomKeyPair {

    private final PublicKey publicKey;
    private final PrivateKey privateKey;

    public CustomKeyPair(PublicKey publicKey, PrivateKey privateKey) {
        this.publicKey = publicKey;
        this.privateKey = privateKey;
    }

    public PublicKey getPublicKey() {
        return publicKey;
    }

    public PrivateKey getPrivateKey() {
        return privateKey;
    }
}

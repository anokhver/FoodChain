package cz.cvut.fel.omo.statisticData;

import java.util.UUID;


/**
 * Class representing a public key of a party
 * is used to pseudo sign the certificates
 */
public class CustomPublicKey {

    private final String key;

    public CustomPublicKey() {
        this.key = UUID.randomUUID().toString();
    }

}

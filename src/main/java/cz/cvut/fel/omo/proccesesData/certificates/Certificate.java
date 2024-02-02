package cz.cvut.fel.omo.proccesesData.certificates;

import cz.cvut.fel.omo.food.ProductType;
import cz.cvut.fel.omo.transactions.Transaction;

import java.time.LocalDateTime;
import java.util.Date;

public class Certificate
{
    //TODO signature
    private final String certificateId;
    private final String issuerId;
    private final String productId;
    private final CustomKeyPair keyPair;
    private final LocalDateTime timestamp;
    private final Transaction preveiousTransaction;
    private boolean isSigned;
    private final Date creationDate;
    private final Date expirationDate;
    private final ProductType productType;

    public Certificate(String certificateId, String issuerId, String productId, CustomKeyPair keyPair, LocalDateTime timestamp, Transaction preveiousTransaction, Date creationDate, Date expirationDate, ProductType productType) {
        this.certificateId = certificateId;
        this.issuerId = issuerId;
        this.productId = productId;
        this.keyPair = keyPair;
        this.timestamp = timestamp;
        this.preveiousTransaction = preveiousTransaction;
        this.creationDate = creationDate;
        this.expirationDate = expirationDate;
        this.productType = productType;
    } //Made this constructor just to fix errors

    public void signContent(String content) {
        // Logic for signing content using the private key
        // Set the 'isSigned' flag and store information about the signature
        this.isSigned = true;
        // Additional logic to store signature details
    }

    public boolean isSigned() {
        return isSigned;
    }

}

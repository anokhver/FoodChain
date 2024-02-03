package cz.cvut.fel.omo.proccesesData.certificates;

import cz.cvut.fel.omo.sendable.ProductType;

import java.io.PrintStream;

/**
 * @param expirationDate Expiration date of the product
 * @param creationDate   Creation date of the product
 */
public record ProductInfo(String productId, int creationDate, int expirationDate, ProductType productType) {

    public void printPrintInfo(PrintStream output) {
        output.printf("| Product ID:        %s%n", productId);
        output.printf("| Product Type:      %s%n", productType.toString());
        output.printf("| Creation date:     %d%n", creationDate);
        output.printf("| Expiration date:   %d%n", expirationDate);
    }
}

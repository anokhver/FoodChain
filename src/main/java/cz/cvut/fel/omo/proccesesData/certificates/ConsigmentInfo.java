package cz.cvut.fel.omo.proccesesData.certificates;

import cz.cvut.fel.omo.sendable.ProductType;

import java.io.PrintStream;

/**
 * @param expirationDate Expiration date of the product
 * @param creationDate   Creation date of the product
 */
public record ConsigmentInfo(String productId, int creationDate, int expirationDate, ProductType productType, int quantity) {

    public void printProductInfo(PrintStream output) {
        output.printf("| Product ID:        %s%n", productId);
        output.printf("| Product Type:      %s%n", productType.toString());
        output.printf("| Creation date:     %d%n", creationDate);
        output.printf("| Expiration date:   %d%n", expirationDate);
        output.printf("| Quantity :   %d%n", quantity);

    }

    public int getExpirationDate() {
        return expirationDate;
    }

    public ProductType getProductType() {
        return productType;
    }
}

package cz.cvut.fel.omo.proccesesData.certificates;

import cz.cvut.fel.omo.sendable.ProductType;

import java.io.PrintStream;

public record ConsigmentInfo(String productId, int creationDate, int daysToExpire, ProductType productType, int quantity) {

    public void printProductInfo(PrintStream output) {
        output.printf("| Product ID:        %s%n", productId);
        output.printf("| Product Type:      %s%n", productType.toString());
        output.printf("| Creation date:     %d%n", creationDate);
        output.printf("| Days to expire:   %d%n", daysToExpire);
        output.printf("| Quantity :   %d%n", quantity);

    }

    public int getExpirationDate() {
        return daysToExpire + creationDate;
    }
    public int geDayToExpire() {
        return daysToExpire;
    }


    public ProductType getProductType() {
        return productType;
    }
}

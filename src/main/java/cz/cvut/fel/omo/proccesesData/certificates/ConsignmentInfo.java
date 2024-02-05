package cz.cvut.fel.omo.proccesesData.certificates;

import cz.cvut.fel.omo.sendable.ProductType;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public record ConsignmentInfo(String productId, int creationDate, int daysToExpire, ProductType productType, int quantity) {

    public void printProductInfo(FileWriter output) throws IOException
    {
        output.write(String.format("| Consignment ID:       %s%n", productId));
        output.write(String.format("| Consignment Type:     %s%n", productType.toString()));
        output.write(String.format("| Creation date:        %d%n", creationDate));
        output.write(String.format("| Days to expire:       %d%n", daysToExpire));
        output.write(String.format("| Quantity :            %d%n", quantity));
    }


    public void printBasicProductInfo(FileWriter output) throws IOException
    {
        output.write(String.format("| Consignment ID:       %s%n", productId));
        output.write(String.format("| Quantity :            %d%n", quantity));
    }

    public int getExpirationDate() {
        return daysToExpire + creationDate;
    }
    public int geDayToExpire() {
        return daysToExpire;
    }
    @Override
    public String productId() { return productId; }
    public ProductType getProductType() {
        return productType;
    }
}

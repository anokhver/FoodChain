package cz.cvut.fel.omo.statisticData.recordsOfInfo;

import cz.cvut.fel.omo.sendable.ProductType;

import java.io.FileWriter;
import java.io.IOException;

/**
 * Class that holds information about consignment
 */
public record ConsignmentInfo(String productId, int creationDate, int daysToExpire, ProductType productType, int quantity) {

    /**
     * Prints more all information about product
     * @param output file to write to
     */
    public void printProductInfo(FileWriter output) throws IOException
    {
        output.write(String.format("| Consignment ID:       %s%n", productId));
        output.write(String.format("| Consignment Type:     %s%n", productType.toString()));
        output.write(String.format("| Creation date:        %d%n", creationDate));
        output.write(String.format("| Days to expire:       %d%n", daysToExpire));
        output.write(String.format("| Quantity :            %d%n", quantity));
    }

    /**
     * Prints basic information about product
     * @param output file to write to
     */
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

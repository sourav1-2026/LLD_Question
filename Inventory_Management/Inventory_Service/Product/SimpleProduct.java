package LLD_question.Inventory_Management.Inventory_Service.Product;

public class SimpleProduct extends Product {
    private String barcode;
    private String serialNumber;
    private double weight;
    private String dimensions;

    public SimpleProduct(String sku, String name, String description, String category,
                         String supplier, double costPrice, double sellingPrice,
                         String barcode, String serialNumber, double weight, String dimensions)
    {
        super(sku, name, description, category, supplier, costPrice, sellingPrice, ProductType.PHYSICAL);
        this.barcode = barcode;
        this.serialNumber = serialNumber;
        this.weight = weight;
        this.dimensions = dimensions;
    }

    @Override
    public double calculateValue() {
        return costPrice;
    }

    @Override
    public String getProductDetails() {
        return String.format("SimpleProduct{sku=%s, name=%s, barcode=%s, price=%.2f}",
                sku, name, barcode, sellingPrice);
    }

    public String getBarcode() { return barcode; }
    public String getSerialNumber() { return serialNumber; }
    public double getWeight() { return weight; }
    public String getDimensions() { return dimensions; }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
        updateLastModified();
    }
    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
        updateLastModified();
    }
    public void setWeight(double weight) {
        this.weight = weight;
        updateLastModified();
    }
    public void setDimensions(String dimensions) {
        this.dimensions = dimensions;
        updateLastModified();
    }

}

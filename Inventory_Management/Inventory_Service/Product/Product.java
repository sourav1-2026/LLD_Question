package LLD_question.Inventory_Management.Inventory_Service.Product;


import java.time.LocalDateTime;

public abstract class Product {
    protected String sku;
    protected String name;
    protected String description;
    protected String category;
    protected String supplier;
    protected double costPrice;
    protected double sellingPrice;
    protected ProductStatus status;
    protected ProductType productType;
    protected LocalDateTime createdAt;
    protected LocalDateTime lastModified;

    public Product(String sku, String name, String description, String category,
                   String supplier, double costPrice, double sellingPrice, ProductType productType) {
        this.sku = sku;
        this.name = name;
        this.description = description;
        this.category = category;
        this.supplier = supplier;
        this.costPrice = costPrice;
        this.sellingPrice = sellingPrice;
        this.productType = productType;
        this.status = ProductStatus.ACTIVE;
        this.createdAt = LocalDateTime.now();
        this.lastModified = LocalDateTime.now();
    }

    // Abstract methods
    public abstract double calculateValue();
    public abstract String getProductDetails();


    public void updateLastModified() {
        this.lastModified = LocalDateTime.now();
    }

    public double getProfitMargin() {
        return sellingPrice - costPrice;
    }

    public double getProfitMarginPercentage() {
        return costPrice > 0 ? ((sellingPrice - costPrice) / costPrice) * 100 : 0;
    }

    // Getters and Setters
    public String getSku() { return sku; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public String getSupplier() { return supplier; }
    public double getCostPrice() { return costPrice; }

    public double getSellingPrice() { return sellingPrice; }
    public ProductStatus getStatus() { return status; }
    public ProductType getProductType() { return productType; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getLastModified() { return lastModified; }

    public void setName(String name) {
        this.name = name;
        updateLastModified();
    }
    public void setDescription(String description) {
        this.description = description;
        updateLastModified();
    }
    public void setCategory(String category) {
        this.category = category;
        updateLastModified();
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
        updateLastModified();
    }
    public void setCostPrice(double costPrice) {
        this.costPrice = costPrice;
        updateLastModified();
    }
    public void setSellingPrice(double sellingPrice) {
        this.sellingPrice = sellingPrice;
        updateLastModified();
    }
    public void setStatus(ProductStatus status) {
        this.status = status;
        updateLastModified();
    }
}




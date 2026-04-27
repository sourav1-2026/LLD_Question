package LLD_question.Inventory_Management.Inventory_Service.Product;

import java.util.ArrayList;
import java.util.List;

public class BundledProduct extends Product {
    private List<Product> bundleComponents;
    private double bundleDiscount;

    public BundledProduct(String sku, String name, String description, String category,
                          String supplier, double sellingPrice, double bundleDiscount) {
        super(sku, name, description, category, supplier, 0, sellingPrice, ProductType.BUNDLED);
        this.bundleComponents = new ArrayList<>();
        this.bundleDiscount = bundleDiscount;
        calculateBundleCost();
    }

    public void addComponent(Product product) {
        bundleComponents.add(product);
        calculateBundleCost();
        updateLastModified();
    }

    public void removeComponent(Product product) {
        bundleComponents.remove(product);
        calculateBundleCost();
        updateLastModified();
    }
    private void calculateBundleCost() {
        this.costPrice = bundleComponents.stream()
                .mapToDouble(Product::getCostPrice)
                .sum();
    }

    @Override
    public double calculateValue() {
        return bundleComponents.stream()
                .mapToDouble(Product::calculateValue)
                .sum();
    }

    @Override
    public String getProductDetails() {
        return String.format("BundledProduct{sku=%s, name=%s, components=%d, discount=%.1f%%, price=%.2f}",
                sku, name, bundleComponents.size(), bundleDiscount, sellingPrice);
    }

    // Getters
    public List<Product> getBundleComponents() { return new ArrayList<>(bundleComponents); }
    public double getBundleDiscount() { return bundleDiscount; }
    public int getComponentCount() { return bundleComponents.size();}
}
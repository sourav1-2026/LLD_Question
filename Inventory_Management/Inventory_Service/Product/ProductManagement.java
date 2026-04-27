package LLD_question.Inventory_Management.Inventory_Service.Product;


import java.util.*;
import java.util.stream.Collectors;

public class ProductManagement {
    private Map<String, Product> products; // SKU -> Product
    private Set<String> categories;
    private Set<String> suppliers;
    private Map<String, Product> productsByBarcode; // Barcode -> Product

    public ProductManagement() {
        this.products = new HashMap<>();
        this.categories = new HashSet<>();
        this.suppliers = new HashSet<>();
        this.productsByBarcode = new HashMap<>();
        initializeDefaultData();
    }

    // FR-4: Add new products
    public boolean addProduct(Product product) {
        if (products.containsKey(product.getSku())) {
            return false;
        }

        products.put(product.getSku(), product);
        categories.add(product.getCategory());
        suppliers.add(product.getSupplier());
        if (product instanceof SimpleProduct) {
            SimpleProduct simpleProduct = (SimpleProduct) product;
            if (simpleProduct.getBarcode() != null && !simpleProduct.getBarcode().isEmpty()) {
                productsByBarcode.put(simpleProduct.getBarcode(), simpleProduct);
            }
        }

        return true;
    }

    // FR-5: View, edit, and deactivate products
    public Product getProductBySku(String sku) {
        return products.get(sku);
    }

    public Product getProductByBarcode(String barcode) {
        return productsByBarcode.get(barcode);
    }

    public boolean updateProduct(String sku, String name, String description,
                                 double costPrice, double sellingPrice) {
        Product product = products.get(sku);
        if (product != null) {
            product.setName(name);
            product.setDescription(description);
            product.setCostPrice(costPrice);
            product.setSellingPrice(sellingPrice);
            return true;
        }
        return false;
    }

    public boolean deactivateProduct(String sku) {
        Product product = products.get(sku);
        if (product != null) {
            product.setStatus(ProductStatus.INACTIVE);
            return true;
        }
        return false;
    }

    public boolean activateProduct(String sku) {
        Product product = products.get(sku);
        if (product != null) {
            product.setStatus(ProductStatus.ACTIVE);
            return true;
        }
        return false;
    }

    public Product getProductByIdentifier(String identifier) {
        // Try SKU first
        Product product = getProductBySku(identifier);
        if (product != null) return product;

        // Try barcode
        product = getProductByBarcode(identifier);
        if (product != null) return product;

        // Try serial number (for simple products)
        return products.values().stream()
                .filter(p -> p instanceof SimpleProduct)
                .map(p -> (SimpleProduct) p)
                .filter(sp -> identifier.equals(sp.getSerialNumber()))
                .findFirst()
                .orElse(null);
    }

    // Search and filter methods
    public List<Product> searchProductsByName(String name) {
        return products.values().stream()
                .filter(product -> product.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Product> getProductsByCategory(String category) {
        return products.values().stream()
                .filter(product -> product.getCategory().equals(category))
                .collect(Collectors.toList());
    }

    public List<Product> getProductsBySupplier(String supplier) {
        return products.values().stream()
                .filter(product -> product.getSupplier().equals(supplier))
                .collect(Collectors.toList());
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }

    public List<Product> getActiveProducts() {
        return products.values().stream()
                .filter(product -> product.getStatus() == ProductStatus.ACTIVE)
                .collect(Collectors.toList());
    }

    public Set<String> getAllCategories() {
        return new HashSet<>(categories);
    }

    public Set<String> getAllSuppliers() {
        return new HashSet<>(suppliers);
    }

    private void initializeDefaultData() {
        categories.addAll(Arrays.asList("Electronics", "Computers", "Phones", "Accessories"));
        suppliers.addAll(Arrays.asList("TechCorp", "GlobalSupplies", "PhoneWorld"));
    }




}

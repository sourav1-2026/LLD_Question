package LLD_question.Inventory_Management.Inventory_Service.Stock;

import LLD_question.Inventory_Management.Inventory_Service.Product.Product;
import LLD_question.Inventory_Management.Inventory_Service.Product.ProductManagement;
import LLD_question.Inventory_Management.Inventory_Service.Product.ProductStatus;
import LLD_question.Inventory_Management.User_Service.User;
import LLD_question.Inventory_Management.User_Service.UserManagement;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class InventoryService {
        // stockItemId -> StockItem
    private Map<String, List<StockTransaction>> transactions; // stockItemId -> Transactions
    private Set<String> locations;
    private int lowStockThreshold;
    private ProductManagement productManagement;
    private UserManagement userManagement;
    private int transactionCounter;
    private Map<String, StockItem> stockItems; // key: sku|location -> StockItem

    public InventoryService(ProductManagement productManagement, UserManagement userManagement) {
        this.stockItems = new HashMap<>();
        this.transactions = new HashMap<>();
        this.locations = new HashSet<>();
        this.lowStockThreshold = 5; // Default threshold
        this.productManagement = productManagement;
        this.userManagement = userManagement;
        this.transactionCounter = 1;

//        initializeDefaultLocations();
    }

    // FR-7: Maintain real-time stock quantities
    // FR-8: Track inventory across multiple locations

    // Receive new stock
    public boolean receiveStock(String sku, String location, int quantity,
                                User user, String reference) {
        if (quantity <= 0) return false;

        Product product = productManagement.getProductBySku(sku);
        if (product == null || product.getStatus() == ProductStatus.INACTIVE) {
            return false;
        }

        StockItem stockItem = getOrCreateStockItem(sku, location);
        int newQuantity = stockItem.getCurrentQuantity() + quantity;

        if (stockItem.updateQuantity(newQuantity)) {
            recordTransaction(stockItem, StockAction.RECEIVE, quantity, user, reference);
            return true;
        }
        return false;
    }

    public boolean sellStock(String sku, String location, int quantity,
                             User user, String reference) {
        if (quantity <= 0) return false;

        StockItem stockItem = getStockItem(sku, location);
        if (stockItem == null || stockItem.getAvailableQuantity() < quantity) {
            return false;
        }

        int newQuantity = stockItem.getCurrentQuantity() - quantity;
        if (stockItem.updateQuantity(newQuantity)) {
            recordTransaction(stockItem, StockAction.SALE, quantity, user, reference);
            return true;
        }
        return false;
    }

    // Reserve stock for pending sales
    public boolean reserveStock(String sku, String location, int quantity, User user) {
        StockItem stockItem = getStockItem(sku, location);
        if (stockItem == null) return false;

        return stockItem.reserveQuantity(quantity);
    }

    // FR-9: Provide dashboard view of low-stock and out-of-stock items
    public List<StockItem> getLowStockItems() {
        return stockItems.values().stream()
                .filter(StockItem::isLowStock)
                .collect(Collectors.toList());
    }

    public List<StockItem> getOutOfStockItems() {
        return stockItems.values().stream()
                .filter(StockItem::isOutOfStock)
                .collect(Collectors.toList());
    }

    public List<StockItem> getCriticalStockItems() {
        return stockItems.values().stream()
                .filter(item -> item.getCurrentQuantity() <= lowStockThreshold)
                .collect(Collectors.toList());
    }

    // FR-10: Track reserved stock for pending sales orders
    public boolean fulfillReservedStock(String sku, String location, int quantity,
                                        User user, String reference) {
        StockItem stockItem = getStockItem(sku, location);
        if (stockItem == null) return false;

        if (stockItem.fulfillReservedQuantity(quantity)) {
            recordTransaction(stockItem, StockAction.SALE, quantity, user, reference);
            return true;
        }
        return false;
    }

    // Adjust stock (for corrections, damage, etc.)
    public boolean adjustStock(String sku, String location, int newQuantity,
                               String reason, User user) {
        StockItem stockItem = getStockItem(sku, location);
        if (stockItem == null) return false;

        int adjustment = newQuantity - stockItem.getCurrentQuantity();
        StockAction action = adjustment > 0 ? StockAction.RECEIVE : StockAction.ADJUSTMENT;

        if (stockItem.updateQuantity(newQuantity)) {
            recordTransaction(stockItem, action, Math.abs(adjustment), user,
                    "ADJUSTMENT: " + reason);
            return true;
        }
        return false;
    }

    // Transfer stock between locations
    public boolean transferStock(String sku, String fromLocation, String toLocation,
                                 int quantity, User user) {
        if (fromLocation.equals(toLocation)) return false;

        StockItem sourceItem = getStockItem(sku, fromLocation);
        StockItem destItem = getOrCreateStockItem(sku, toLocation);

        if (sourceItem == null || sourceItem.getAvailableQuantity() < quantity) {
            return false;
        }

        // Remove from source
        int sourceNewQty = sourceItem.getCurrentQuantity() - quantity;
        sourceItem.updateQuantity(sourceNewQty);
        recordTransaction(sourceItem, StockAction.TRANSFER, quantity, user,
                "Transfer to " + toLocation);

        // Add to destination
        int destNewQty = destItem.getCurrentQuantity() + quantity;
        destItem.updateQuantity(destNewQty);
        recordTransaction(destItem, StockAction.TRANSFER, quantity, user,
                "Transfer from " + fromLocation);

        return true;
    }

    // Get stock information
    public StockItem getStockItem(String sku, String location) {
        String key = generateStockItemKey(sku, location);
        return stockItems.get(key);
    }

    public int getStockLevel(String sku, String location) {
        StockItem stockItem = getStockItem(sku, location);
        return stockItem != null ? stockItem.getCurrentQuantity() : 0;
    }

    public int getAvailableStock(String sku, String location) {
        StockItem stockItem = getStockItem(sku, location);
        return stockItem != null ? stockItem.getAvailableQuantity() : 0;
    }

    public double getTotalStockValue() {
        return stockItems.values().stream()
                .mapToDouble(StockItem::getStockValue)
                .sum();
    }

    public List<StockItem> searchStockItemsByProductName(String name) {
        return stockItems.values().stream()
                .filter(item -> item.getProduct().getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<StockItem> getStockItemsByLocation(String location) {
        return stockItems.values().stream()
                .filter(item -> item.getLocation().equals(location))
                .collect(Collectors.toList());
    }

    public List<StockItem> getStockItemsByStatus(InventoryStatus status) {
        return stockItems.values().stream()
                .filter(item -> item.getStatus() == status)
                .collect(Collectors.toList());
    }
    public List<StockTransaction> getStockMovementReport(LocalDateTime startDate, LocalDateTime endDate) {
        return transactions.values().stream()
                .flatMap(List::stream)
                .filter(tx -> !tx.getTimestamp().isBefore(startDate) && !tx.getTimestamp().isAfter(endDate))
                .collect(Collectors.toList());
    }

    public List<StockTransaction> getTransactionsForProduct(String sku) {
        return transactions.values().stream()
                .flatMap(List::stream)
                .filter(tx -> tx.getStockItem().getProduct().getSku().equals(sku))
                .collect(Collectors.toList());
    }

    private StockItem getOrCreateStockItem(String sku, String location) {
        String key = generateStockItemKey(sku, location);
        StockItem stockItem = stockItems.get(key);

        if (stockItem == null) {
            Product product = productManagement.getProductBySku(sku);
            if (product == null) return null;

            String stockItemId = "STK_" + System.currentTimeMillis() + "_" + transactionCounter++;
            stockItem = new StockItem(stockItemId, product, location, 10, 100); // Default levels
            stockItems.put(key, stockItem);
            transactions.put(key, new ArrayList<>());
        }

        return stockItem;
    }

    private void recordTransaction(StockItem stockItem, StockAction action, int quantity,
                                   User user, String reference) {
        String transactionId = "TX_" + System.currentTimeMillis() + "_" + transactionCounter++;
        StockTransaction transaction = new StockTransaction(transactionId, stockItem, action,
                quantity, user, reference);

        String key = generateStockItemKey(stockItem.getProduct().getSku(), stockItem.getLocation());
        transactions.get(key).add(transaction);
    }

    private String generateStockItemKey(String sku, String location) {
        return sku + "|" + location;
    }

    private void initializeDefaultLocations() {
        locations.addAll(Arrays.asList("Main Warehouse", "Store Front", "Online Stock", "Returns Area"));
    }

    // Getters and Setters
    public Set<String> getLocations() { return new HashSet<>(locations); }
    public int getLowStockThreshold() { return lowStockThreshold; }
    public void setLowStockThreshold(int threshold) { this.lowStockThreshold = threshold; }

    public void addLocation(String location) { locations.add(location); }
    public void removeLocation(String location) { locations.remove(location); }

}

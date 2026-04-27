package LLD_question.Inventory_Management.Inventory_Service.Stock;

import LLD_question.Inventory_Management.Inventory_Service.Product.Product;
import LLD_question.Inventory_Management.Inventory_Service.Product.ProductStatus;

import java.time.LocalDateTime;

public class StockItem {
    private String stockItemId;
    private Product product;
    private String location;
    private int currentQuantity;
    private int minStockLevel;
    private int maxStockLevel;
    private int reservedQuantity;
    private InventoryStatus status;
    private LocalDateTime lastStockTake;
    private LocalDateTime createdAt;

    public StockItem(String stockItemId, Product product, String location,
                     int minStockLevel, int maxStockLevel) {
        this.stockItemId = stockItemId;
        this.product = product;
        this.location = location;
        this.minStockLevel = minStockLevel;
        this.maxStockLevel = maxStockLevel;
        this.currentQuantity = 0;
        this.reservedQuantity = 0;
        this.status = InventoryStatus.OUT_OF_STOCK;
        this.createdAt = LocalDateTime.now();
        this.lastStockTake = LocalDateTime.now();
        updateStatus();
    }

    public boolean updateQuantity(int newQuantity) {
        if (newQuantity < 0) {
            return false;
        }
        this.currentQuantity = newQuantity;
        updateStatus();
        this.lastStockTake = LocalDateTime.now();
        return true;
    }

//     Reserve quantity for pending sales
    public boolean reserveQuantity(int quantity) {
        if (quantity <= 0 || quantity > getAvailableQuantity()) {
            return false;
        }
        this.reservedQuantity += quantity;
        return true;
    }

    public boolean releaseReservedQuantity(int quantity) {
        if (quantity <= 0 || quantity > reservedQuantity) {
            return false;
        }
        this.reservedQuantity -= quantity;
        return true;
    }

    // Fulfill reserved quantity (convert reserved to sold)
    public boolean fulfillReservedQuantity(int quantity) {
        if (quantity <= 0 || quantity > reservedQuantity || quantity > currentQuantity) {
            return false;
        }
        this.reservedQuantity -= quantity;
        this.currentQuantity -= quantity;
        updateStatus();
        return true;
    }

    // Get available quantity (current - reserved)
    public int getAvailableQuantity() {
        return currentQuantity - reservedQuantity;
    }

    public boolean isLowStock() {
        return currentQuantity <= minStockLevel && currentQuantity > 0;
    }

    // Check if out of stock
    public boolean isOutOfStock() {
        return currentQuantity == 0;
    }

    // Update stock level thresholds
    public void updateStockLevels(int minLevel, int maxLevel) {
        this.minStockLevel = minLevel;
        this.maxStockLevel = maxLevel;
        updateStatus();
    }

    public double getStockValue() {
        return currentQuantity * product.getCostPrice();
    }

    private void updateStatus() {
        if (currentQuantity == 0) {
            status = InventoryStatus.OUT_OF_STOCK;
        } else if (currentQuantity <= minStockLevel) {
            status = InventoryStatus.LOW_STOCK;
        } else {
            status = InventoryStatus.IN_STOCK;
        }

        if (product.getStatus() == ProductStatus.DISCONTINUED) {
            status = InventoryStatus.DISCONTINUED;
        }
    }
    // Getters
    public String getStockItemId() { return stockItemId; }
    public Product getProduct() { return product; }
    public String getLocation() { return location; }
    public int getCurrentQuantity() { return currentQuantity; }
    public int getReservedQuantity() { return reservedQuantity; }
    public int getMinStockLevel() { return minStockLevel; }
    public int getMaxStockLevel() { return maxStockLevel; }
    public InventoryStatus getStatus() { return status; }
    public LocalDateTime getLastStockTake() { return lastStockTake; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    @Override
    public String toString() {
        return String.format("StockItem{id=%s, product=%s, location=%s, qty=%d, reserved=%d, status=%s}",
                stockItemId, product.getName(), location, currentQuantity, reservedQuantity, status);
    }

}

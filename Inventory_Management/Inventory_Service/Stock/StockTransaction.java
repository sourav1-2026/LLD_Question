package LLD_question.Inventory_Management.Inventory_Service.Stock;

import LLD_question.Inventory_Management.User_Service.User;

import java.time.LocalDateTime;

public class StockTransaction {
    private String transactionId;
    private StockItem stockItem;
    private StockAction action;
    private int quantity;
    private int previousQuantity;
    private int newQuantity;
    private String reference;
    private User user;
    private String notes;
    private LocalDateTime timestamp;

    public StockTransaction(String transactionId, StockItem stockItem, StockAction action,
                            int quantity, User user, String reference) {
        this.transactionId = transactionId;
        this.stockItem = stockItem;
        this.action = action;
        this.quantity = quantity;
        this.previousQuantity = stockItem.getCurrentQuantity();
        this.user = user;
        this.reference = reference;
        this.timestamp = LocalDateTime.now();

        switch (action) {
            case RECEIVE, RETURN -> this.newQuantity = previousQuantity + quantity;
            case SALE, DAMAGED -> this.newQuantity = previousQuantity - quantity;
            case ADJUSTMENT -> this.newQuantity = quantity;
            default -> this.newQuantity = previousQuantity;
        }
    }
    public StockTransaction(String transactionId, StockItem stockItem, StockAction action,
                            int quantity, User user, String reference, String notes) {
        this(transactionId, stockItem, action, quantity, user, reference);
        this.notes = notes;
    }
    public String getTransactionId() { return transactionId; }
    public StockItem getStockItem() { return stockItem; }
    public StockAction getAction() { return action; }
    public int getQuantity() { return quantity; }
    public int getPreviousQuantity() { return previousQuantity; }
    public int getNewQuantity() { return newQuantity; }
    public User getUser() { return user; }
    public String getReference() { return reference; }
    public String getNotes() { return notes; }
    public LocalDateTime getTimestamp() { return timestamp; }

    public void setNotes(String notes) { this.notes = notes; }

    @Override
    public String toString() {
        return String.format("StockTransaction{id=%s, action=%s, product=%s, qty=%d, user=%s}",
                transactionId, action, stockItem.getProduct().getName(), quantity, user.getUsername());
    }
}

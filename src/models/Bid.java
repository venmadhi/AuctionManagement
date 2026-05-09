package models;

public class Bid {
    private String id;
    private String itemId;
    private String userId;
    private double bidAmount;

    public Bid(String id, String itemId, String userId, double bidAmount) {
        this.id = id;
        this.itemId = itemId;
        this.userId = userId;
        this.bidAmount = bidAmount;
    }

    public String getId() {
        return id;
    }

    public String getItemId() {
        return itemId;
    }

    public String getUserId() {
        return userId;
    }

    public double getBidAmount() {
        return bidAmount;
    }

    @Override
    public String toString() {
        return String.format("Bid ID: %s | User: %s | Amount: $%.2f", id, userId, bidAmount);
    }
}

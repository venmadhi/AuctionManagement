package models;

public class Item {
    private String id;
    private String name;
    private String description;
    private double startingPrice;
    private double currentHighestBid;
    private String highestBidderId;
    private String sellerId;
    private boolean isActive;

    public Item(String id, String name, String description, double startingPrice, String sellerId) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.startingPrice = startingPrice;
        this.currentHighestBid = startingPrice;
        this.highestBidderId = null; 
        this.sellerId = sellerId;
        this.isActive = true; 
      }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getStartingPrice() {
        return startingPrice;
    }

    public double getCurrentHighestBid() {
        return currentHighestBid;
    }

    public void setCurrentHighestBid(double currentHighestBid) {
        this.currentHighestBid = currentHighestBid;
    }

    public String getHighestBidderId() {
        return highestBidderId;
    }

    public void setHighestBidderId(String highestBidderId) {
        this.highestBidderId = highestBidderId;
    }

    public String getSellerId() {
        return sellerId;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    @Override
    public String toString() {
        return String.format("Item ID: %s | Name: %s | Active: %s | Current Bid: $%.2f",
                id, name, isActive, currentHighestBid);
    }
}

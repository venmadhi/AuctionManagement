package controllers;

import models.Item;
import models.User;
import services.AuctionService;

import java.util.List;
import java.util.Scanner;

public class AuctionController {
    private AuctionService auctionService;
    private Scanner scanner;

    public AuctionController(AuctionService auctionService, Scanner scanner) {
        this.auctionService = auctionService;
        this.scanner = scanner;
    }

    public void displayActiveItems() {
        List<Item> activeItems = auctionService.getActiveItems();
        if (activeItems.isEmpty()) {
            System.out.println("No active auctions currently.");
            return;
        }

        System.out.println("\n--- Active Auctions ---");
        for (Item item : activeItems) {
            System.out.println(item);
        }
    }

    public void displayItemsBySeller(User user) {
        List<Item> sellerItems = auctionService.getItemsBySeller(user.getId());
        if (sellerItems.isEmpty()) {
            System.out.println("No items found under your account.");
            return;
        }

        System.out.println("\n--- My Auctions ---");
        for (Item item : sellerItems) {
            System.out.println(item);
        }
    }

    public void handleAddAuctionItem(User user) {
        System.out.print("Enter item name: ");
        String name = scanner.nextLine();
        System.out.print("Enter item description: ");
        String description = scanner.nextLine();

        System.out.print("Enter starting price: $");
        try {
            double startPrice = Double.parseDouble(scanner.nextLine());
            auctionService.addItem(name, description, startPrice, user.getId());
            System.out.println("Item '" + name + "' added successfully for auction.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid price format. Failed to add item.");
        }
    }

    public void handleCloseAuction(User user) {
        displayItemsBySeller(user);
        System.out.print("\nEnter the Item ID to close (or type 'cancel'): ");
        String itemId = scanner.nextLine();

        if (itemId.equalsIgnoreCase("cancel"))
            return;

        String result = auctionService.closeAuction(itemId, user.getId());

        switch (result) {
            case "SUCCESS":
                Item item = auctionService.getItemById(itemId);
                System.out.println("Auction for '" + item.getName() + "' is now closed.");
                if (item.getHighestBidderId() != null) {
                    System.out.println("The winner is User ID: " + item.getHighestBidderId() + " with a bid of $"
                            + item.getCurrentHighestBid());
                } else {
                    System.out.println("The auction closed with no bids.");
                }
                break;
            case "ITEM_NOT_FOUND":
                System.out.println("Item not found. Please verify the Item ID.");
                break;
            case "UNAUTHORIZED":
                System.out.println("You cannot close an auction you did not create.");
                break;
            case "ALREADY_CLOSED":
                System.out.println("This auction is already closed.");
                break;
        }
    }

    public void displayAllAuctions() {
        List<Item> items = auctionService.getAllAuctions();
        if (items.isEmpty()) {
            System.out.println("No auctions available.");
            return;
        }

        System.out.println("\n--- All Auctions ---");
        for (Item item : items) {
            System.out.println(item);
        }
    }

    public void handleAdminRemoveAuction() {
        displayAllAuctions();
        System.out.print("\nEnter the Item ID of the auction to remove (or type 'cancel'): ");
        String itemId = scanner.nextLine();

        if (itemId.equalsIgnoreCase("cancel"))
            return;

        boolean success = auctionService.removeItem(itemId);
        if (success) {
            System.out.println("Auction removed successfully.");
        } else {
            System.out.println("Auction not found.");
        }
    }
}

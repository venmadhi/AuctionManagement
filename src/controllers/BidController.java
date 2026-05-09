package controllers;

import models.Bid;
import models.Item;
import models.User;
import services.AuctionService;
import services.BidService;

import java.util.List;
import java.util.Scanner;

public class BidController {
    private BidService bidService;
    private AuctionService auctionService;
    private AuctionController auctionController;
    private Scanner scanner;

    public BidController(BidService bidService, AuctionService auctionService, AuctionController auctionController,
            Scanner scanner) {
        this.bidService = bidService;
        this.auctionService = auctionService;
        this.auctionController = auctionController;
        this.scanner = scanner;
    }

    public void handlePlaceBid(User user) {
        auctionController.displayActiveItems();
        System.out.print("\nEnter the Item ID you want to bid on (or type 'cancel'): ");
        String itemId = scanner.nextLine();

        if (itemId.equalsIgnoreCase("cancel"))
            return;

        System.out.print("Enter your bid amount: $");
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            String result = bidService.placeBid(itemId, user, amount);

            switch (result) {
                case "SUCCESS":
                    Item item = auctionService.getItemById(itemId);
                    System.out.println("Bid placed successfully for $" + amount + " on '" + item.getName() + "'.");
                    break;
                case "ITEM_NOT_FOUND":
                    System.out.println("Item not found. Please verify the Item ID.");
                    break;
                case "AUCTION_CLOSED":
                    System.out.println("This auction is closed. You can no longer place bids.");
                    break;
                case "SELLER_BID_DENIED":
                    System.out.println("You cannot place a bid on your own item.");
                    break;
                case "BID_TOO_LOW":
                    Item i = auctionService.getItemById(itemId);
                    System.out.println("Bid rejected. Your bid must be higher than the current highest bid ($"
                            + i.getCurrentHighestBid() + ").");
                    break;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount format. Bid failed.");
        }
    }

    public void displayBidsByUser(User user) {
        List<Bid> userBids = bidService.getBidsByUser(user.getId());
        if (userBids.isEmpty()) {
            System.out.println("You have not placed any bids yet.");
            return;
        }

        System.out.println("\n--- My Bids ---");
        int count = 1;
        for (Bid bid : userBids) {
            Item item = auctionService.getItemById(bid.getItemId());
            if (item != null) {
                System.out.printf("%d. Item: %s | Amount fixed by seller: $%.2f | Bid Amount: $%.2f | Current Item Price: $%.2f | Auction Active: %s\n",
                        count++, item.getName(), item.getStartingPrice(), bid.getBidAmount(), item.getCurrentHighestBid(), item.isActive());
            } else {
                System.out.printf("%d. Bid ID: %s | Amount: $%.2f | Item details unavailable\n", count++, bid.getId(),
                        bid.getBidAmount());
            }
        }
    }
}

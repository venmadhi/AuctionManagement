import controllers.AuctionController;
import controllers.BidController;
import controllers.UserController;
import models.User;
import repositories.BidRepository;
import repositories.ItemRepository;
import repositories.UserRepository;
import services.AuctionService;
import services.BidService;
import services.UserService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        UserRepository userRepository = new UserRepository();
        ItemRepository itemRepository = new ItemRepository();
        BidRepository bidRepository = new BidRepository();

        UserService userService = new UserService(userRepository);
        AuctionService auctionService = new AuctionService(itemRepository);
        BidService bidService = new BidService(bidRepository, itemRepository);
        UserController userController = new UserController(userService, scanner);
        AuctionController auctionController = new AuctionController(auctionService, scanner);
        BidController bidController = new BidController(bidService, auctionService, auctionController, scanner);

        System.out.println("==========================================");
        System.out.println("  Welcome to the Auction Management System  ");
        System.out.println("==========================================");

        boolean running = true;
        while (running) {
            User loggedInUser = userService.getLoggedInUser();

            if (loggedInUser == null) {
                running = displayMainMenu(scanner, userController);
            } else {
                switch (loggedInUser.getRole()) {
                    case "Buyer":
                        displayBuyerMenu(scanner, loggedInUser, auctionController, bidController, userController);
                        break;
                    case "Seller":
                        displaySellerMenu(scanner, loggedInUser, auctionController, userController);
                        break;
                    case "Admin":
                        displayAdminMenu(scanner, auctionController, userController);
                        break;
                    default:
                        System.out.println("Invalid role detected. Logging out.");
                        userController.handleLogout();
                }
            }
        }
        System.out.println("Thank you for using the Auction Management System.");
        scanner.close();
    }

    private static boolean displayMainMenu(Scanner scanner, UserController userController) {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.print("Select an option: ");

        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                userController.handleRegister();
                return true;
            case "2":
                userController.handleLogin();
                return true;
            case "3":
                return false;
            default:
                System.out.println("Invalid option. Please try again.");
                return true;
        }
    }

    private static void displayBuyerMenu(Scanner scanner, User user, AuctionController auctionController,
            BidController bidController, UserController userController) {
        System.out.println("\n--- Buyer Menu ---");
        System.out.println("1. View Active Auction Items");
        System.out.println("2. Place Bid");
        System.out.println("3. View My Bids");
        System.out.println("4. Logout");
        System.out.print("Select an option: ");

        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                auctionController.displayActiveItems();
                break;
            case "2":
                bidController.handlePlaceBid(user);
                break;
            case "3":
                bidController.displayBidsByUser(user);
                break;
            case "4":
                userController.handleLogout();
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    private static void displaySellerMenu(Scanner scanner, User user, AuctionController auctionController,
            UserController userController) {
        System.out.println("\n--- Seller Menu ---");
        System.out.println("1. Add Auction Item");
        System.out.println("2. View My Items");
        System.out.println("3. Close Auction");
        System.out.println("4. Logout");
        System.out.print("Select an option: ");

        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                auctionController.handleAddAuctionItem(user);
                break;
            case "2":
                auctionController.displayItemsBySeller(user);
                break;
            case "3":
                auctionController.handleCloseAuction(user);
                break;
            case "4":
                userController.handleLogout();
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    private static void displayAdminMenu(Scanner scanner, AuctionController auctionController,
            UserController userController) {
        System.out.println("\n--- Admin Menu ---");
        System.out.println("1. View All Users");
        System.out.println("2. View All Auctions");
        System.out.println("3. Remove User");
        System.out.println("4. Remove Auction");
        System.out.println("5. Logout");
        System.out.print("Select an option: ");

        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                userController.displayAllUsers();
                break;
            case "2":
                auctionController.displayAllAuctions();
                break;
            case "3":
                userController.handleAdminRemoveUser();
                break;
            case "4":
                auctionController.handleAdminRemoveAuction();
                break;
            case "5":
                userController.handleLogout();
                break;
            default:
                System.out.println("Invalid option.");
        }
    }
}

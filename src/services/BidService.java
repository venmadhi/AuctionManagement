package services;

import models.Bid;
import models.Item;
import models.User;
import repositories.BidRepository;
import repositories.ItemRepository;

import java.util.List;
import java.util.UUID;

public class BidService {
    private BidRepository bidRepository;
    private ItemRepository itemRepository;

    public BidService(BidRepository bidRepository, ItemRepository itemRepository) {
        this.bidRepository = bidRepository;
        this.itemRepository = itemRepository;
    }

    public String placeBid(String itemId, User user, double amount) {
        Item item = itemRepository.findById(itemId);

        if (item == null) {
            return "ITEM_NOT_FOUND";
        }

        if (!item.isActive()) {
            return "AUCTION_CLOSED";
        }

        if (item.getSellerId().equals(user.getId())) {
            return "SELLER_BID_DENIED";
        }

        if (amount <= item.getCurrentHighestBid()) {
            return "BID_TOO_LOW";
        }

        // Create the new bid
        String id = UUID.randomUUID().toString();
        Bid newBid = new Bid(id, itemId, user.getId(), amount);
        bidRepository.save(newBid);

        // Update the item's highest bid and bidder
        item.setCurrentHighestBid(amount);
        item.setHighestBidderId(user.getId());
        itemRepository.save(item);

        return "SUCCESS";
    }

    public List<Bid> getBidsByUser(String userId) {
        return bidRepository.findByUserId(userId);
    }
}

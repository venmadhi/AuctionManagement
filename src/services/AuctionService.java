package services;

import models.Item;
import repositories.ItemRepository;

import java.util.List;
import java.util.UUID;

public class AuctionService {
    private ItemRepository itemRepository;

    public AuctionService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public Item addItem(String name, String description, double startingPrice, String sellerId) {
        String id = UUID.randomUUID().toString().substring(0, 8);
        Item newItem = new Item(id, name, description, startingPrice, sellerId);
        itemRepository.save(newItem);
        return newItem;
    }

    public List<Item> getActiveItems() {
        return itemRepository.findByActive(true);
    }

    public Item getItemById(String itemId) {
        return itemRepository.findById(itemId);
    }

    public List<Item> getItemsBySeller(String sellerId) {
        return itemRepository.findBySellerId(sellerId);
    }

    public String closeAuction(String itemId, String sellerId) {
        Item item = itemRepository.findById(itemId);

        if (item == null) {
            return "ITEM_NOT_FOUND";
        }

        if (!item.getSellerId().equals(sellerId)) {
            return "UNAUTHORIZED";
        }

        if (!item.isActive()) {
            return "ALREADY_CLOSED";
        }

        item.setActive(false);
        itemRepository.save(item);
        return "SUCCESS";
    }

    // Admin Feature
    public List<Item> getAllAuctions() {
        return itemRepository.findAll();
    }

    // Admin Feature
    public boolean removeItem(String itemId) {
        return itemRepository.removeById(itemId);
    }
}

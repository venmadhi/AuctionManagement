package repositories;

import models.Item;
import utils.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemRepository {

    public ItemRepository() {
        // Initialization handled by DB
    }

    public void save(Item item) {
        String sql = "INSERT INTO items (id, name, description, starting_price, current_highest_bid, highest_bidder_id, seller_id, is_active) "
                +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE name=?, description=?, starting_price=?, current_highest_bid=?, highest_bidder_id=?, seller_id=?, is_active=?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, item.getId());
            stmt.setString(2, item.getName());
            stmt.setString(3, item.getDescription());
            stmt.setDouble(4, item.getStartingPrice());
            stmt.setDouble(5, item.getCurrentHighestBid());
            stmt.setString(6, item.getHighestBidderId());
            stmt.setString(7, item.getSellerId());
            stmt.setBoolean(8, item.isActive());

            stmt.setString(9, item.getName());
            stmt.setString(10, item.getDescription());
            stmt.setDouble(11, item.getStartingPrice());
            stmt.setDouble(12, item.getCurrentHighestBid());
            stmt.setString(13, item.getHighestBidderId());
            stmt.setString(14, item.getSellerId());
            stmt.setBoolean(15, item.isActive());

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Item findById(String id) {
        String sql = "SELECT * FROM items WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRowToItem(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Item> findAll() {
        List<Item> items = new ArrayList<>();
        String sql = "SELECT * FROM items";
        try (Connection conn = DatabaseConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                items.add(mapRowToItem(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return items;
    }

    public List<Item> findByActive(boolean isActive) {
        List<Item> items = new ArrayList<>();
        String sql = "SELECT * FROM items WHERE is_active = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setBoolean(1, isActive);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    items.add(mapRowToItem(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return items;
    }

    public List<Item> findBySellerId(String sellerId) {
        List<Item> items = new ArrayList<>();
        String sql = "SELECT * FROM items WHERE seller_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, sellerId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    items.add(mapRowToItem(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return items;
    }

    public boolean removeById(String id) {
        String sql = "DELETE FROM items WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, id);
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private Item mapRowToItem(ResultSet rs) throws SQLException {
        Item item = new Item(
                rs.getString("id"),
                rs.getString("name"),
                rs.getString("description"),
                rs.getDouble("starting_price"),
                rs.getString("seller_id"));
        item.setCurrentHighestBid(rs.getDouble("current_highest_bid"));
        item.setHighestBidderId(rs.getString("highest_bidder_id"));
        item.setActive(rs.getBoolean("is_active"));
        return item;
    }
}

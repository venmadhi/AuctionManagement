package repositories;

import models.Bid;
import utils.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BidRepository {

    public BidRepository() {
        // Initialization handled by DB
    }

    public void save(Bid bid) {
        String sql = "INSERT INTO bids (id, item_id, user_id, bid_amount) VALUES (?, ?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE item_id=?, user_id=?, bid_amount=?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, bid.getId());
            stmt.setString(2, bid.getItemId());
            stmt.setString(3, bid.getUserId());
            stmt.setDouble(4, bid.getBidAmount());

            stmt.setString(5, bid.getItemId());
            stmt.setString(6, bid.getUserId());
            stmt.setDouble(7, bid.getBidAmount());

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Bid> findByItemId(String itemId) {
        List<Bid> bids = new ArrayList<>();
        String sql = "SELECT * FROM bids WHERE item_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, itemId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    bids.add(mapRowToBid(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bids;
    }

    public List<Bid> findByUserId(String userId) {
        List<Bid> bids = new ArrayList<>();
        String sql = "SELECT * FROM bids WHERE user_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    bids.add(mapRowToBid(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bids;
    }

    public List<Bid> findAll() {
        List<Bid> bids = new ArrayList<>();
        String sql = "SELECT * FROM bids";
        try (Connection conn = DatabaseConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                bids.add(mapRowToBid(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bids;
    }

    private Bid mapRowToBid(ResultSet rs) throws SQLException {
        return new Bid(
                rs.getString("id"),
                rs.getString("item_id"),
                rs.getString("user_id"),
                rs.getDouble("bid_amount"));
    }
}

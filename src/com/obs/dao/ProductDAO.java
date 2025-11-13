package com.obs.dao;
import java.sql.*;
import java.util.*;
import com.obs.model.Product;

public class ProductDAO {
    public boolean addProduct(Product p) throws Exception {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("INSERT INTO products(name, base_price, highest_bid) VALUES(?,?,?)"))
        {
            ps.setString(1, p.getName());
            ps.setDouble(2, p.getBasePrice());
            ps.setDouble(3, p.getHighestBid());
            return ps.executeUpdate() > 0;
        }
    }

    public List<Product> getAllProducts() throws Exception {
        List<Product> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM products")) {
            while (rs.next()) {
                Product p = new Product(rs.getInt("id"), rs.getString("name"), rs.getDouble("base_price"), rs.getDouble("highest_bid"), rs.getString("bidder_name"));
                list.add(p);
            }
        }
        return list;
    }

    public void placeBid(int productId, double bidAmount, String bidderName) throws Exception {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("UPDATE products SET highest_bid=?, bidder_name=? WHERE id=? AND highest_bid < ?")) {
            ps.setDouble(1, bidAmount);
            ps.setString(2, bidderName);
            ps.setInt(3, productId);
            ps.setDouble(4, bidAmount);
            ps.executeUpdate();
        }
    }
}

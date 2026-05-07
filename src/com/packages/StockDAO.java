package com.packages;


	import java.sql.Connection;
	import java.sql.PreparedStatement;

	public class StockDAO {

	    public void recordStock(int productId, int qty, String action) {
	        String sql = "INSERT INTO stock (product_id, change_qty, action) VALUES (?, ?, ?)";

	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setInt(1, productId);
	            ps.setInt(2, qty);
	            ps.setString(3, action);

	            ps.executeUpdate();
	            System.out.println("Stock updated.");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}



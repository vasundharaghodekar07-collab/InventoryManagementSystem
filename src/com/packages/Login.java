package com.packages;


	import java.sql.Connection;
	import java.sql.PreparedStatement;
	import java.sql.ResultSet;
	import java.util.Scanner;

	public class Login {

	    public boolean authenticate() {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter username: ");
	        String username = sc.nextLine();

	        System.out.print("Enter password: ");
	        String password = sc.nextLine();

	        String sql = "SELECT * FROM users WHERE username=? AND password=?";

	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setString(1, username);
	            ps.setString(2, password);

	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                System.out.println("Login successful!");
	                return true;
	            } else {
	                System.out.println("Invalid credentials.");
	                return false;
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return false;
	    }
	}



package com.packages;

    import javax.swing.*;
	import java.awt.*;
	import java.sql.Connection;
	import java.sql.PreparedStatement;
	import java.sql.ResultSet;

	public class LoginGUI {

	    public static boolean authenticate(JFrame parentFrame) {
	        // Create panel for input
	        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));

	        JLabel userLabel = new JLabel("Username:");
	        JTextField userField = new JTextField();

	        JLabel passLabel = new JLabel("Password:");
	        JPasswordField passField = new JPasswordField();

	        panel.add(userLabel);
	        panel.add(userField);
	        panel.add(passLabel);
	        panel.add(passField);

	        // Show dialog
	        int result = JOptionPane.showConfirmDialog(parentFrame, panel,
	                "Login", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

	        if (result != JOptionPane.OK_OPTION) {
	            return false; // Cancelled
	        }

	        String username = userField.getText();
	        String password = new String(passField.getPassword());

	        String sql = "SELECT * FROM users WHERE username=? AND password=?";

	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setString(1, username);
	            ps.setString(2, password);

	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                JOptionPane.showMessageDialog(parentFrame, "Login successful!");
	                return true;
	            } else {
	                JOptionPane.showMessageDialog(parentFrame, "Invalid credentials.");
	                return false;
	            }

	        } catch (Exception e) {
	            JOptionPane.showMessageDialog(parentFrame, "Error: " + e.getMessage());
	            e.printStackTrace();
	        }

	        return false;
	    }
	}




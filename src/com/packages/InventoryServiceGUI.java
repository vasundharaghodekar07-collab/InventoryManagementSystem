package com.packages;
import java.util.List;
import java.util.stream.Collectors;
public class InventoryServiceGUI {
	
        private ProductDAO dao = new ProductDAO();
	    private StockDAO stockDAO = new StockDAO();

	    // Add product (values come from GUI)
	    public void addProduct(int id, String name, int qty, double price) {
	        Product p = new Product(id, name, qty, price, null);
	        dao.addProduct(p);
	        stockDAO.recordStock(id, qty, "ADD");
	    }

	    // Return all products (GUI will display)
	    public List<Product> viewProducts() {
	        return dao.getAllProducts();
	    }

	    // Return filtered list
	    public List<Product> searchByName(String name) {
	        return dao.getAllProducts()
	                .stream()
	                .filter(p -> p.getName().equalsIgnoreCase(name))
	                .collect(Collectors.toList());
	    }

	    public void deleteProduct(int id) {
	        dao.deleteProduct(id);
	        stockDAO.recordStock(id, 0, "DELETE");
	    }
	}




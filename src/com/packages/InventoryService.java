package com.packages;


	import java.util.List;
	import java.util.Scanner;
	import java.util.stream.Collectors;

	public class InventoryService {
	    private ProductDAO dao = new ProductDAO();
	    private StockDAO stockDAO = new StockDAO();
	    private Scanner sc = new Scanner(System.in);

	    public void addProduct() {
	        System.out.print("Enter ID: ");
	        int id = sc.nextInt();
	        sc.nextLine();

	        System.out.print("Enter name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter quantity: ");
	        int qty = sc.nextInt();

	        System.out.print("Enter price: ");
	        double price = sc.nextDouble();

	        Product p = new Product(id, name, qty, price, null);
	        dao.addProduct(p);

	        stockDAO.recordStock(id, qty, "ADD");
	    }

	    public List<Product> viewProducts() {
	        List<Product> list = dao.getAllProducts();
	        list.forEach(Product::display);
			return list;
	    }

	    public List<Product> searchByName() {
	        System.out.print("Enter product name: ");
	        sc.nextLine();
	        String name = sc.nextLine();

	        List<Product> filtered = dao.getAllProducts()
	                .stream()
	                .filter(p -> p.getName().equalsIgnoreCase(name))
	                .collect(Collectors.toList());

	        filtered.forEach(Product::display);
			return filtered;
	    }

	    public void deleteProduct() {
	        System.out.print("Enter product ID to delete: ");
	        int id = sc.nextInt();

	       
			dao.deleteProduct(id);
	        stockDAO.recordStock(id, 0 , "DELETE");
	    }
	    
	    //show expensive products
	    public void showExpensiveProducts() {
	        System.out.print("Enter minimum price: ");
	        double minPrice = sc.nextDouble();

	        dao.getAllProducts()
	                .stream()
	                .filter(p -> p.getPrice() >= minPrice)
	                .forEach(Product::display);
	    }

	   

		
	}



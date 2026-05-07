package com.packages;


	import java.time.LocalDateTime;

	public class Stock {
	    private int id;
	    private int productId;
	    private int changeQty;
	    private String action;
	    private LocalDateTime actionTime;

	    public Stock(int id, int productId, int changeQty,
	                 String action, LocalDateTime actionTime) {
	        this.id = id;
	        this.productId = productId;
	        this.changeQty = changeQty;
	        this.action = action;
	        this.actionTime = actionTime;
	    }

	    public int getProductId() {
	        return productId;
	    }

	    public int getChangeQty() {
	        return changeQty;
	    }

	    public String getAction() {
	        return action;
	    }
	}


package com.wareops.entity;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "orderItem")
public class OrderItem {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int orderItemId;

	    private int orderId;
	    private int productId;
	    private int qty;
	    private double sellingPrice;

	    public int getOrderItemId() {
	        return orderItemId;
	    }

	    public void setOrderItemId(int orderItemId) {
	        this.orderItemId = orderItemId;
	    }

	    public int getOrderId() {
	        return orderId;
	    }

	    public void setOrderId(int orderId) {
	        this.orderId = orderId;
	    }

	    public int getProductId() {
	        return productId;
	    }

	    public void setProductId(int productId) {
	        this.productId = productId;
	    }

	    public int getQty() {
	        return qty;
	    }

	    public void setQty(int qty) {
	        this.qty = qty;
	    }

	    public double getSellingPrice() {
	        return sellingPrice;
	    }

	    public void setSellingPrice(double sellingPrice) {
	        this.sellingPrice = sellingPrice;
	    }
}

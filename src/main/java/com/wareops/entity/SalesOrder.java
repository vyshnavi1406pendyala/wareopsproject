package com.wareops.entity;
import java.time.LocalDate;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "salesOrder")
public class SalesOrder {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int orderId;

	    private int warehouseId;
	    private int customerId;

	    @Temporal(TemporalType.DATE)
	    private LocalDate orderDate;

	    @Temporal(TemporalType.DATE)
	    private LocalDate promisedDate;

	    private String status;

	    public int getOrderId() {
	        return orderId;
	    }

	    public void setOrderId(int orderId) {
	        this.orderId = orderId;
	    }

	    public int getWarehouseId() {
	        return warehouseId;
	    }

	    public void setWarehouseId(int warehouseId) {
	        this.warehouseId = warehouseId;
	    }

	    public int getCustomerId() {
	        return customerId;
	    }

	    public void setCustomerId(int customerId) {
	        this.customerId = customerId;
	    }

	    public LocalDate getOrderDate() {
	        return orderDate;
	    }

	    public void setOrderDate(LocalDate localDate) {
	        this.orderDate = localDate;
	    }

	    public LocalDate getPromisedDate() {
	        return promisedDate;
	    }

	    public void setPromisedDate(LocalDate localDate) {
	        this.promisedDate = localDate;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }
}

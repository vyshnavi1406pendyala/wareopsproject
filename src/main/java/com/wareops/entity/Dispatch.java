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
@Table(name = "dispatch")
public class Dispatch {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int dispatchId;

	    private int warehouseId;
	    private int orderId;

	    @Temporal(TemporalType.DATE)
	    private LocalDate dispatchDate;

	    private String courier;
	    private String trackingNo;

	    @Temporal(TemporalType.DATE)
	    private LocalDate deliveredDate;

	    private String status;

	    public int getDispatchId() {
	        return dispatchId;
	    }

	    public void setDispatchId(int dispatchId) {
	        this.dispatchId = dispatchId;
	    }

	    public int getWarehouseId() {
	        return warehouseId;
	    }

	    public void setWarehouseId(int warehouseId) {
	        this.warehouseId = warehouseId;
	    }

	    public int getOrderId() {
	        return orderId;
	    }

	    public void setOrderId(int orderId) {
	        this.orderId = orderId;
	    }

	    public LocalDate getDispatchDate() {
	        return dispatchDate;
	    }

	    public void setDispatchDate(LocalDate localDate) {
	        this.dispatchDate = localDate;
	    }

	    public String getCourier() {
	        return courier;
	    }

	    public void setCourier(String courier) {
	        this.courier = courier;
	    }

	    public String getTrackingNo() {
	        return trackingNo;
	    }

	    public void setTrackingNo(String trackingNo) {
	        this.trackingNo = trackingNo;
	    }

	    public LocalDate getDeliveredDate() {
	        return deliveredDate;
	    }

	    public void setDeliveredDate(LocalDate delivered) {
	        this.deliveredDate = delivered;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }
}

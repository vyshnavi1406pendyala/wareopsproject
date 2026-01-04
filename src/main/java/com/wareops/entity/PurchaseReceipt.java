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
@Table(name = "purchaseReceipt")
public class PurchaseReceipt {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int receiptId;

	    private int warehouseId;
	    private int supplierId;

	    @Temporal(TemporalType.DATE)
	    private LocalDate receiptDate;

	    private String invoiceNo;
	    private double totalAmount;

	    public int getReceiptId() {
	        return receiptId;
	    }

	    public void setReceiptId(int receiptId) {
	        this.receiptId = receiptId;
	    }

	    public int getWarehouseId() {
	        return warehouseId;
	    }

	    public void setWarehouseId(int warehouseId) {
	        this.warehouseId = warehouseId;
	    }

	    public int getSupplierId() {
	        return supplierId;
	    }

	    public void setSupplierId(int supplierId) {
	        this.supplierId = supplierId;
	    }

	    public LocalDate getReceiptDate() {
	        return receiptDate;
	    }

	    public void setReceiptDate(LocalDate localDate) {
	        this.receiptDate = localDate;
	    }

	    public String getInvoiceNo() {
	        return invoiceNo;
	    }

	    public void setInvoiceNo(String invoiceNo) {
	        this.invoiceNo = invoiceNo;
	    }

	    public double getTotalAmount() {
	        return totalAmount;
	    }

	    public void setTotalAmount(double totalAmount) {
	        this.totalAmount = totalAmount;
	    }
}

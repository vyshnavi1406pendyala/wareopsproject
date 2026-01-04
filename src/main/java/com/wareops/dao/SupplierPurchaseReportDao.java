package com.wareops.dao;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;
public class SupplierPurchaseReportDao {
	 public List<Object[]> getSupplierWisePurchaseSummary() {

	        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

	            String hql =
	                    "select r.supplierId, sum(i.qty), sum(i.qty * i.unitCost) " +
	                    "from PurchaseReceipt r, PurchaseItem i " +
	                    "where r.receiptId = i.receiptId " +
	                    "group by r.supplierId " +
	                    "order by sum(i.qty * i.unitCost) desc";

	            return session.createQuery(hql, Object[].class).list();
	        }
	    }
}

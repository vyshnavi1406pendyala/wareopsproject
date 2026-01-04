package com.wareops.dao;
import com.wareops.entity.PurchaseItem;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
public class PurchaseItemDao {
	 public void save(PurchaseItem item) {
	        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	            Transaction tx = session.beginTransaction();
	            session.save(item);
	            tx.commit();
	        }
	    }
}

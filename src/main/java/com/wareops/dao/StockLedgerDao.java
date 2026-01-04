package com.wareops.dao;
import com.wareops.entity.StockLedger;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class StockLedgerDao {
	 public void save(StockLedger ledger) {
	        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	            Transaction tx = session.beginTransaction();
	            session.save(ledger);
	            tx.commit();
	        }
	    }
}

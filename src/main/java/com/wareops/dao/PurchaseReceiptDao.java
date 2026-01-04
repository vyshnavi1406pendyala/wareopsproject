package com.wareops.dao;
import com.wareops.entity.PurchaseReceipt;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
public class PurchaseReceiptDao {
	public void save(PurchaseReceipt receipt) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.save(receipt);
            tx.commit();
        }
    }

    public PurchaseReceipt getById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(PurchaseReceipt.class, id);
        }
    }
}

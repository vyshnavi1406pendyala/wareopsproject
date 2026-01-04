package com.wareops.dao;
import com.wareops.entity.Supplier;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
public class SupplierDao {
	 public void save(Supplier supplier) {
	        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	            Transaction tx = session.beginTransaction();
	            session.save(supplier);
	            tx.commit();
	        }
	    }

	    public Supplier getById(int id) {
	        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	            return session.get(Supplier.class, id);
	        }
	    }

	    public List<Supplier> getAll() {
	        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	            return session.createQuery("from Supplier", Supplier.class).list();
	        }
	    }
}

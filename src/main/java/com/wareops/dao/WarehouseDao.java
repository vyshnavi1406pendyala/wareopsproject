package com.wareops.dao;
import com.wareops.entity.Warehouse;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
public class WarehouseDao {
	 public void save(Warehouse warehouse) {
	        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	            Transaction tx = session.beginTransaction();
	            session.save(warehouse);
	            tx.commit();
	        }
	    }

	    public Warehouse getById(int id) {
	        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	            return session.get(Warehouse.class, id);
	        }
	    }

	    public List<Warehouse> getAll() {
	        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	            return session.createQuery("from Warehouse", Warehouse.class).list();
	        }
	    }
}

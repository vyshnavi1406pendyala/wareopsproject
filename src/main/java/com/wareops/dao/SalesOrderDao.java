package com.wareops.dao;
import com.wareops.entity.SalesOrder;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
public class SalesOrderDao {
	 public void save(SalesOrder salesOrder) {

	        Transaction tx = null;

	        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	            tx = session.beginTransaction();
	            session.save(salesOrder);
	            tx.commit();
	        }
	    }

	    public SalesOrder getById(int orderId) {

	        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	            return session.get(SalesOrder.class, orderId);
	        }
	    }

	    public List<SalesOrder> getAll() {

	        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	            return session.createQuery(
	                    "from SalesOrder",
	                    SalesOrder.class
	            ).list();
	        }
	    }

	    public List<SalesOrder> getByStatus(String status) {

	        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	            return session.createQuery(
	                    "from SalesOrder s where s.status = :status",
	                    SalesOrder.class
	            ).setParameter("status", status)
	             .list();
	        }
	    }

	    public void update(SalesOrder salesOrder) {

	        Transaction tx = null;

	        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	            tx = session.beginTransaction();
	            session.update(salesOrder);
	            tx.commit();
	        }
	    }
}

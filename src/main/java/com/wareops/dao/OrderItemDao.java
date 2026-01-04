package com.wareops.dao;
import com.wareops.entity.OrderItem;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class OrderItemDao {
	public void save(OrderItem orderItem) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(orderItem);
            tx.commit();
        }
    }

    public OrderItem getById(int id) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(OrderItem.class, id);
        }
    }

    public List<OrderItem> getByOrderId(int orderId) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "from OrderItem oi where oi.orderId = :oid",
                    OrderItem.class
            ).setParameter("oid", orderId)
             .list();
        }
    }

    public void delete(int orderItemId) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            OrderItem item = session.get(OrderItem.class, orderItemId);
            if (item != null) {
                session.delete(item);
            }
            tx.commit();
        }
    }
}

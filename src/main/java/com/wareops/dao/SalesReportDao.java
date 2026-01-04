package com.wareops.dao;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class SalesReportDao {
	public List<Object[]> getMonthlySalesRevenueByWarehouse(int month, int year) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            String hql =
                    "select o.warehouseId, sum(i.qty * i.sellingPrice) " +
                    "from SalesOrder o, OrderItem i " +
                    "where o.orderId = i.orderId " +
                    "and month(o.orderDate) = :m " +
                    "and year(o.orderDate) = :y " +
                    "and o.status <> 'CANCELLED' " +
                    "group by o.warehouseId " +
                    "order by sum(i.qty * i.sellingPrice) desc";

            return session.createQuery(hql, Object[].class)
                    .setParameter("m", month)
                    .setParameter("y", year)
                    .list();
        }
    }

    public List<Object[]> getTopSellingProductsByQuantity(int month, int year) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            String hql =
                    "select i.productId, sum(i.qty) " +
                    "from SalesOrder o, OrderItem i " +
                    "where o.orderId = i.orderId " +
                    "and month(o.orderDate) = :m " +
                    "and year(o.orderDate) = :y " +
                    "and o.status <> 'CANCELLED' " +
                    "group by i.productId " +
                    "order by sum(i.qty) desc";

            return session.createQuery(hql, Object[].class)
                    .setParameter("m", month)
                    .setParameter("y", year)
                    .list();
        }
    }
}

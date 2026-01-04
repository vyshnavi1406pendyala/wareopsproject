package com.wareops.dao;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;

import java.time.LocalDate;
import java.util.List;
public class SlowMovingProductReportDao {

    public List<Object[]> getSlowMovingProducts(int months) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            LocalDate cutoffDate = LocalDate.now().minusMonths(months);

            String hql =
                    "select p.productId, p.sku, p.name, p.category, p.unitPrice, p.status " +
                    "from Product p " +
                    "where p.productId not in ( " +
                    "   select i.productId " +
                    "   from SalesOrder o, OrderItem i " +
                    "   where o.orderId = i.orderId " +
                    "   and o.orderDate >= :cutoff " +
                    "   and o.status <> 'CANCELLED' " +
                    ") " +
                    "order by p.name asc";

            return session.createQuery(hql, Object[].class)
                    .setParameter("cutoff", java.sql.Date.valueOf(cutoffDate))
                    .list();
        }
    }
}

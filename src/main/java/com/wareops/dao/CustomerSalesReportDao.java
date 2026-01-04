package com.wareops.dao;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;
public class CustomerSalesReportDao {
	public List<Object[]> getCustomerWiseSalesSummary() {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            String hql =
                    "select o.customerId, sum(i.qty), sum(i.qty * i.sellingPrice) " +
                    "from SalesOrder o, OrderItem i " +
                    "where o.orderId = i.orderId " +
                    "and o.status <> 'CANCELLED' " +
                    "group by o.customerId " +
                    "order by sum(i.qty * i.sellingPrice) desc";

            return session.createQuery(hql, Object[].class).list();
        }
    }
}

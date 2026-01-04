package com.wareops.dao;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;
public class DispatchReportDao {
	public List<Object[]> getPendingDispatchOrders() {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            String hql =
                    "select d.dispatchId, d.orderId, d.warehouseId, " +
                    "d.dispatchDate, d.courier, d.trackingNo, d.status " +
                    "from Dispatch d " +
                    "where d.status <> 'DELIVERED' " +
                    "order by d.dispatchDate asc";

            return session.createQuery(hql, Object[].class).list();
        }
    }
}

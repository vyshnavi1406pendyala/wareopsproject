package com.wareops.dao;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;
public class InventoryReportDao {
	public List<Object[]> getLowStockProducts() {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            String hql =
                    "select p.productId, p.name, " +
                    "sum(case when s.movementType = 'IN' then s.qty else -s.qty end), " +
                    "p.reorderLevel " +
                    "from Product p, StockLedger s " +
                    "where p.productId = s.productId " +
                    "group by p.productId, p.name, p.reorderLevel " +
                    "having sum(case when s.movementType = 'IN' then s.qty else -s.qty end) <= p.reorderLevel " +
                    "order by sum(case when s.movementType = 'IN' then s.qty else -s.qty end) asc";

            return session.createQuery(hql, Object[].class).list();
        }
    }
}

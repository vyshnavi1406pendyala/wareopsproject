package com.wareops.dao;

import com.wareops.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;
public class WarehouseStockReportDao {
	public List<Object[]> getWarehouseWiseStockSummary() {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            String hql =
                    "select s.warehouseId, s.productId, " +
                    "sum(case when s.movementType = 'IN' then s.qty else -s.qty end) " +
                    "from StockLedger s " +
                    "group by s.warehouseId, s.productId " +
                    "order by s.warehouseId, s.productId";

            return session.createQuery(hql, Object[].class).list();
        }
    }
}

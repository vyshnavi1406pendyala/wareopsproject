package com.wareops.dao;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;
public class WarehousePerformanceReportDao {
	  public List<Object[]> getWarehousePerformanceSummary() {

	        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

	            String hql =
	                    "select s.warehouseId, " +
	                    "sum(case when s.movementType = 'IN' then s.qty else 0 end), " +
	                    "sum(case when s.movementType = 'OUT' then s.qty else 0 end), " +
	                    "sum(case when s.movementType = 'IN' then s.qty else -s.qty end) " +
	                    "from StockLedger s " +
	                    "group by s.warehouseId " +
	                    "order by s.warehouseId";

	            return session.createQuery(hql, Object[].class).list();
	        }
	    }
}

package com.wareops.dao;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;
public class ReturnReportDao {
	 public List<Object[]> getWarehouseWiseReturnSummary() {

	        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

	            String hql =
	                    "select r.warehouseId, sum(r.qty), sum(r.refundAmount) " +
	                    "from ReturnLog r " +
	                    "group by r.warehouseId " +
	                    "order by sum(r.qty) desc";

	            return session.createQuery(hql, Object[].class).list();
	        }
	    }
}

package com.wareops.dao;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;
public class ProductStatusReportDao {
	 public List<Object[]> getInactiveProducts() {

	        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

	            String hql =
	                    "select p.productId, p.sku, p.name, p.category, p.unitPrice, p.status " +
	                    "from Product p " +
	                    "where p.status = 'INACTIVE' " +
	                    "order by p.name asc";

	            return session.createQuery(hql, Object[].class).list();
	        }
	    }
}

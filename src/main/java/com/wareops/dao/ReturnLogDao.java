package com.wareops.dao;
import com.wareops.entity.ReturnLog;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;
public class ReturnLogDao {
	 public void save(ReturnLog r) {
	        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
	            Transaction tx = s.beginTransaction();
	            s.save(r);
	            tx.commit();
	        }
	    }

	    public List<ReturnLog> getOpenReturns() {
	        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
	            return s.createQuery(
	                "from ReturnLog r where r.status = 'OPEN'", ReturnLog.class)
	                .list();
	        }
	    }
}

package com.wareops.dao;
import com.wareops.util.HibernateUtil;
import org.hibernate.Session;
public class BusinessSummaryReportDao {
	public Object[] getOverallBusinessSummary() {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            String purchaseHql =
                    "select sum(i.qty * i.unitCost) " +
                    "from PurchaseItem i";

            String salesHql =
                    "select sum(i.qty * i.sellingPrice) " +
                    "from SalesOrder o, OrderItem i " +
                    "where o.orderId = i.orderId " +
                    "and o.status <> 'CANCELLED'";

            String returnHql =
                    "select sum(r.refundAmount) " +
                    "from ReturnLog r";

            Double totalPurchase =
                    session.createQuery(purchaseHql, Double.class).uniqueResult();

            Double totalSales =
                    session.createQuery(salesHql, Double.class).uniqueResult();

            Double totalReturns =
                    session.createQuery(returnHql, Double.class).uniqueResult();

            if (totalPurchase == null) totalPurchase = 0.0;
            if (totalSales == null) totalSales = 0.0;
            if (totalReturns == null) totalReturns = 0.0;

            Double netRevenue = totalSales - totalReturns;

            return new Object[] {
                    totalPurchase,
                    totalSales,
                    totalReturns,
                    netRevenue
            };
        }
    }
}

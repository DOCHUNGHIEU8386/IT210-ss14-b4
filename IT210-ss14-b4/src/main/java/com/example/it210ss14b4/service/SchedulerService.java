package com.example.it210ss14b4.service;

public class SchedulerService {

    public void releaseExpiredOrders() {

        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            List<Order> expiredOrders = session.createQuery(
                            "FROM Order WHERE status = 'PENDING' AND expiredAt <= :now",
                            Order.class
                    ).setParameter("now", LocalDateTime.now())
                    .getResultList();

            for (Order order : expiredOrders) {

                Product product = session.get(Product.class, order.getProductId());

                if (product != null) {
                    product.setStock(product.getStock() + order.getQuantity());
                }

                order.setStatus("EXPIRED");
            }

            tx.commit();

            System.out.println("Đã hoàn kho cho " + expiredOrders.size() + " đơn");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("Scheduler lỗi: " + e.getMessage());
        } finally {
            session.close();
        }
    }
}
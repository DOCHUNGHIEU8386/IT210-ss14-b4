package com.example.it210ss14b4.service;

public class CartService {

    public void reserveProduct(Long productId, int quantity) {

        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Product product = session.get(Product.class, productId);

            if (product == null) {
                throw new RuntimeException("Sản phẩm không tồn tại");
            }

            if (product.getStock() < quantity) {
                System.out.println("Không đủ hàng");
                return;
            }

            // trừ kho tạm
            product.setStock(product.getStock() - quantity);

            Order order = new Order();
            order.setProductId(productId);
            order.setQuantity(quantity);
            order.setStatus("PENDING");
            order.setExpiredAt(LocalDateTime.now().plusMinutes(15));

            session.save(order);

            tx.commit();

            System.out.println("Giữ hàng thành công 15 phút");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("Lỗi: " + e.getMessage());
        } finally {
            session.close();
        }
    }
}
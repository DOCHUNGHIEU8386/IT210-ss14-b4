package com.example.it210ss14b4;

public class MainApp {

    public static void main(String[] args) {

        CartService cart = new CartService();
        SchedulerService scheduler = new SchedulerService();

        // user giữ hàng
        cart.reserveProduct(1L, 1);

        // giả lập scheduler chạy mỗi 10s
        new Thread(() -> {
            while (true) {
                scheduler.releaseExpiredOrders();
                try {
                    Thread.sleep(10000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
}
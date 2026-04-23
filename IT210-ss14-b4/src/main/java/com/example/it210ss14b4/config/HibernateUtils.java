package com.example.it210ss14b4.config;


import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtils {

    private static final SessionFactory sessionFactory;

    static {
        try {
            // Load config từ hibernate.cfg.xml
            Configuration configuration = new Configuration();
            configuration.configure("hibernate.cfg.xml");

            sessionFactory = configuration.buildSessionFactory();

        } catch (Throwable ex) {
            System.err.println("Lỗi khởi tạo SessionFactory: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    // Lấy SessionFactory
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    // Đóng SessionFactory khi shutdown app
    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
}
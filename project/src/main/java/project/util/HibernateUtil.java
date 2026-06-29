package project.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static SessionFactory factory;
    static {
        try {
            factory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .buildSessionFactory();
        } catch (Exception e) {
            System.err.println("Hibernate SessionFactory creation failed: " + e.getMessage());
            factory = null;
        }
    }

    public static synchronized SessionFactory getFactory() {
        if (factory == null) {
            try {
                factory = new Configuration()
                        .configure("hibernate.cfg.xml")
                        .buildSessionFactory();
            } catch (Exception e) {
                System.err.println("Hibernate SessionFactory creation failed on retry: " + e.getMessage());
                return null;
            }
        }
        return factory;
    }
}
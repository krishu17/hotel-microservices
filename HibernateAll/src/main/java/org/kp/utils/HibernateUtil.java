package org.kp.utils;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static SessionFactory sessionFactory;

    static {

        try {
            if (sessionFactory == null){
                sessionFactory =  new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
            }

        }catch (RuntimeException ex){
            System.out.println("Error while creating the session Factory "+ ex.getMessage()
            );
        }

    }

    public static SessionFactory getSessionFactory(){
        return sessionFactory;
    }
}

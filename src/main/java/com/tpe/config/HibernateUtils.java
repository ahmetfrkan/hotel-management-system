package com.tpe.config;

import com.tpe.entity.Guest;
import com.tpe.entity.Hotel;
import com.tpe.entity.Reservation;
import com.tpe.entity.Room;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtils {
    private static SessionFactory sessionFactory;

    public static void initialize() {
        try {
            Configuration config = new Configuration().configure("hibernate.cfg.xml");
            config.addAnnotatedClass(Hotel.class)
                    .addAnnotatedClass(Room.class)
                    .addAnnotatedClass(Guest.class)
                    .addAnnotatedClass(Reservation.class);
            sessionFactory = config.buildSessionFactory();
        } catch (HibernateException e) {
            System.err.println("SessionFactory initialization failed!");
        }
    }

    public static Session createSession(){
        return sessionFactory.openSession();
    }

    public static void shutdown(){
        sessionFactory.close();
    }

    public static void closeSession(Session session) {
        if (session != null && session.isOpen()) {
            session.close();
        }
    }
}
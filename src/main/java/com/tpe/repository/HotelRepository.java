package com.tpe.repository;

import com.tpe.config.HibernateUtils;
import com.tpe.entity.Hotel;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class HotelRepository implements RepositoryInterface<Hotel, Long> {

    @Override
    public void save(Hotel entity) {
        Session session = null;
        try {
            session = HibernateUtils.createSession();
            Transaction tx = session.beginTransaction();
            session.persist(entity);
            tx.commit();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }finally {
            HibernateUtils.closeSession(session);
        }
    }

    @Override
    public Hotel findById(Long identifier) {
        Session session = null;
        try {
            session = HibernateUtils.createSession();
            return session.find(Hotel.class, identifier);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }finally {
            HibernateUtils.closeSession(session);
        }
    }

    @Override
    public List<Hotel> findAll() {
        Session session = null;
        try {
            session = HibernateUtils.createSession();
            return session.createQuery("FROM Hotel ORDER BY id ASC", Hotel.class).getResultList();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }finally {
            HibernateUtils.closeSession(session);
        }
    }

    @Override
    public void update(Hotel entity) {
        Session session = null;
        try {
            session = HibernateUtils.createSession();
            Transaction tx = session.beginTransaction();
            session.merge(entity);
            tx.commit();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }finally {
            HibernateUtils.closeSession(session);
        }
    }

    @Override
    public void delete(Hotel entity) {
        Session session = null;
        try {
            session = HibernateUtils.createSession();
            Transaction tx = session.beginTransaction();
            Hotel mergedHotel = session.merge(entity);
            session.remove(mergedHotel);

            tx.commit();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }finally {
            HibernateUtils.closeSession(session);
        }
    }
}
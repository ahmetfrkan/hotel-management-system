package com.tpe.repository;

import com.tpe.config.HibernateUtils;
import com.tpe.entity.Hotel;
import com.tpe.entity.Room;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class RoomRepository implements RepositoryInterface<Room, Long> {
    @Override
    public void save(Room entity) {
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
    public Room findById(Long identifier) {
        Session session = null;
        try {
            session = HibernateUtils.createSession();
            return session.find(Room.class, identifier);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }finally {
            HibernateUtils.closeSession(session);
        }
    }

    @Override
    public List<Room> findAll() {
        Session session = null;
        try {
            session = HibernateUtils.createSession();
            return session.createQuery("FROM Room ORDER BY id ASC", Room.class).getResultList();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }finally {
            HibernateUtils.closeSession(session);
        }
    }

    public List<Room> findAllBelongingToHotel(Hotel matchingHotel) {
        Session session = null;
        try {
            session = HibernateUtils.createSession();
            return session.createQuery("FROM Room WHERE hotel = :h ORDER BY id ASC", Room.class)
                    .setParameter("h", matchingHotel)
                    .getResultList();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }finally {
            HibernateUtils.closeSession(session);
        }
    }

    @Override
    public void update(Room entity) {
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
    public void delete(Room entity) {
        Session session = null;
        try {
            session = HibernateUtils.createSession();
            Transaction tx = session.beginTransaction();
            Room mergedRoom = session.merge(entity);
            session.remove(mergedRoom);
            tx.commit();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }finally {
            HibernateUtils.closeSession(session);
        }
    }
}
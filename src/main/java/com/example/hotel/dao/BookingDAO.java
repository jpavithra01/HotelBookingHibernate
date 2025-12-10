package com.example.hotel.dao;

import com.example.hotel.model.Booking;
import com.example.hotel.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class BookingDAO {

    public void saveBooking(Booking booking) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(booking);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public Booking getBooking(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Booking.class, id);
        }
    }

    public List<Booking> getAllBookings() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Booking", Booking.class).list();
        }
    }

 // ------------------ DELETE BOOKING BY ROOM ID ------------------
    public void deleteBookingByRoomId(int roomId) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            // Fetch the booking for the given room
            Booking booking = session.createQuery(
                    "FROM Booking WHERE room.id = :roomId", Booking.class)
                    .setParameter("roomId", roomId)
                    .uniqueResult();

            if (booking != null) {
                session.delete(booking); // delete while session is open and transaction active
            }

            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

}

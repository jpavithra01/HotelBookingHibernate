package com.example.hotel.service;

import com.example.hotel.dao.RoomDAO;
import com.example.hotel.dao.CustomerDAO;
import com.example.hotel.dao.BookingDAO;
import com.example.hotel.model.Room;
import com.example.hotel.model.Customer;
import com.example.hotel.model.Booking;

import java.time.LocalDate;
import java.util.List;

public class HotelService {

    private RoomDAO roomDAO = new RoomDAO();
    private CustomerDAO customerDAO = new CustomerDAO();
    private BookingDAO bookingDAO = new BookingDAO();

    // ------------------ ROOM SERVICES ------------------

    public void addRoom(String number, String type, double price, boolean available) {
        Room room = new Room(number, type, price, available);
        roomDAO.saveRoom(room);
        System.out.println("Room added successfully!");
    }

    public List<Room> listRooms() {
        return roomDAO.getAllRooms();
    }

    public Room getRoom(int id) {
        return roomDAO.getRoom(id);
    }

    // ------------------ CUSTOMER SERVICES ------------------

    public void addCustomer(String name, String phone) {
        Customer customer = new Customer(name, phone);
        customerDAO.saveCustomer(customer);
        System.out.println("Customer added!");
    }

    public Customer getCustomer(int id) {
        return customerDAO.getCustomer(id);
    }

    // ------------------ BOOKING SERVICES ------------------

    public void createBooking(int roomId, int customerId, LocalDate checkIn, LocalDate checkOut) {
        Room room = roomDAO.getRoom(roomId);
        Customer customer = customerDAO.getCustomer(customerId);

        if (room == null) {
            System.out.println("Room not found!");
            return;
        }

        if (!room.isAvailable()) {
            System.out.println("Room is already booked!");
            return;
        }

        Booking booking = new Booking(room, customer, checkIn, checkOut);
        bookingDAO.saveBooking(booking);

        // Update room status to unavailable
        room.setAvailable(false);
        roomDAO.updateRoom(room);

        System.out.println("Booking successful!");
    }

    public List<Booking> listBookings() {
        return bookingDAO.getAllBookings();
    }

    // ------------------ VACATE ROOM ------------------
    public void vacateRoom(int roomId) {
        Room room = roomDAO.getRoom(roomId);

        if (room == null) {
            System.out.println("Room not found!");
            return;
        }

        if (room.isAvailable()) {
            System.out.println("Room is already vacant!");
            return;
        }

        // Remove booking for this room
        bookingDAO.deleteBookingByRoomId(roomId);

        // Mark room as available
        room.setAvailable(true);
        roomDAO.updateRoom(room);

        System.out.println("Room " + room.getRoomNumber() + " has been vacated and booking removed.");
    }
}

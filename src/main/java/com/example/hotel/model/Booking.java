package com.example.hotel.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private LocalDate checkInDate;
    private LocalDate checkOutDate;

    @ManyToOne(fetch = FetchType.EAGER)  // <-- important
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne(fetch = FetchType.EAGER)  // <-- important
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    public Booking() {}

    public Booking(Room room, Customer customer, LocalDate checkInDate, LocalDate checkOutDate) {
        this.room = room;
        this.customer = customer;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    // getters and setters
    public int getId() { return id; }
    public LocalDate getCheckInDate() { return checkInDate; }
    public LocalDate getCheckOutDate() { return checkOutDate; }
    public Customer getCustomer() { return customer; }
    public Room getRoom() { return room; }

    public void setCustomer(Customer customer) { this.customer = customer; }
    public void setRoom(Room room) { this.room = room; }
}

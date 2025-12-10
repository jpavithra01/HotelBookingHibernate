package com.example.hotel.app;

import com.example.hotel.service.HotelService;

import java.time.LocalDate;
import java.util.Scanner;

public class HotelApp {

    public static void main(String[] args) {

        HotelService service = new HotelService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== HOTEL BOOKING SYSTEM =====");
            System.out.println("1. Add Room");
            System.out.println("2. Add Customer");
            System.out.println("3. Book Room");
            System.out.println("4. View All Rooms");
            System.out.println("5. View All Bookings");
            System.out.println("6. vacate Room");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear input

            switch (choice) {

                case 1:
                    System.out.print("Room Number: ");
                    String rNum = sc.nextLine();

                    System.out.print("Room Type (AC/Non-AC): ");
                    String rType = sc.nextLine();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Available (true/false): ");
                    boolean avail = sc.nextBoolean();

                    service.addRoom(rNum, rType, price, avail);
                    break;

                case 2:
                    System.out.print("Customer Name: ");
                    String cName = sc.nextLine();

                    System.out.print("Customer Phone: ");
                    String cPhone = sc.nextLine();

                    service.addCustomer(cName, cPhone);
                    break;

                case 3:
                    System.out.print("Room ID: ");
                    int roomId = sc.nextInt();

                    System.out.print("Customer ID: ");
                    int customerId = sc.nextInt();

                    System.out.print("Check-in Date (YYYY-MM-DD): ");
                    LocalDate inDate = LocalDate.parse(sc.next());

                    System.out.print("Check-out Date (YYYY-MM-DD): ");
                    LocalDate outDate = LocalDate.parse(sc.next());

                    service.createBooking(roomId, customerId, inDate, outDate);
                    break;

                case 4:
                    System.out.println("\n--- All Rooms ---");
                    service.listRooms().forEach(r ->
                            System.out.println("ID: " + r.getId() +
                                    " | Room: " + r.getRoomNumber() +
                                    " | Type: " + r.getRoomType() +
                                    " | Price: " + r.getPrice() +
                                    " | Available: " + r.isAvailable())
                    );
                    break;

                case 5:
                    System.out.println("\n--- All Bookings ---");
                    service.listBookings().forEach(b ->
                            System.out.println("Booking ID: " + b.getId() +
                                    " | Room: " + b.getRoom().getRoomNumber() +
                                    " | Customer: " + b.getCustomer().getName() +
                                    " | In: " + b.getCheckInDate() +
                                    " | Out: " + b.getCheckOutDate())
                    );
                    break;

               
                case 6:
                    System.out.print("Enter Room ID to vacate: ");
                    int vacateRoomId = sc.nextInt();
                    service.vacateRoom(vacateRoomId);      
                    break;
                    
                case 7:
                    System.out.println("Closing application...");
                    sc.close();
                    System.exit(0);
                    


                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

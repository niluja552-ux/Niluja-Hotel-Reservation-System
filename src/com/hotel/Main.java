package com.hotel.main;

import com.hotel.model.Customer;
import com.hotel.service.HotelService;
import com.hotel.exception.RoomNotAvailableException;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        HotelService service = new HotelService();

        while (true) {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. Show Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    service.showAvailableRooms();
                    break;

                case 2:
                    System.out.print("Enter Booking ID: ");
                    int bookingId = scanner.nextInt();

                    System.out.print("Enter Customer ID: ");
                    int customerId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = scanner.nextLine();

                    System.out.print("Enter Room Number: ");
                    int roomNumber = scanner.nextInt();

                    Customer customer = new Customer(customerId, name, phone);

                    try {
                        service.bookRoom(bookingId, customer, roomNumber);
                    } catch (RoomNotAvailableException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 3:
                    System.out.print("Enter Booking ID to cancel: ");
                    int cancelId = scanner.nextInt();
                    service.cancelBooking(cancelId);
                    break;

                case 4:
                    System.out.println("Thank you!");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
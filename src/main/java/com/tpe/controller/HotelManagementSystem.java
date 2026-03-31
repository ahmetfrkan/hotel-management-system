package com.tpe.controller;

import com.tpe.config.HibernateUtils;
import com.tpe.repository.HotelRepository;
import com.tpe.repository.RoomRepository;
import com.tpe.service.HotelService;
import com.tpe.service.RoomService;

import java.util.InputMismatchException;
import java.util.Scanner;

public class HotelManagementSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        HibernateUtils.initialize();

        HotelRepository hotelRepository = new HotelRepository();
        HotelService hotelService = new HotelService(hotelRepository);

        RoomRepository roomRepository = new RoomRepository();
        RoomService roomService = new RoomService(roomRepository, hotelService);

        displayMenu(input, hotelService, roomService);
    }

    private static void displayMenu(Scanner input, HotelService hotelService, RoomService roomService) {
        boolean exit = false;
        while (!exit) {
            try {
                System.out.println("""
                    ======== HOTEL MANAGEMENT SYSTEM ========
                    1 - Hotel Operations
                    2 - Room Operations
                    3 - Reservation Operations
                    4 - Guest Operations
                    0 - Exit
                    
                    Please choose an option:
                    """);

                int choice = input.nextInt();
                input.nextLine();

                switch (choice) {
                    case 1:
                        displayHotelOperations(input, hotelService);
                        break;
                    case 2:
                        displayRoomOperations(input, roomService);
                        break;
                    case 3:
                        displayReservationOperations(input);
                        break;
                    case 4:
                        displayGuestOperations(input);
                        break;
                    case 0:
                        System.out.println("Have a nice day!");
                        HibernateUtils.shutdown();
                        exit = true;
                        break;
                    default:
                        System.out.println("Invalid option, please try again.");
                        break;
                }
            } catch (InputMismatchException inputMismatchException) {
                input.nextLine();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void displayHotelOperations(Scanner input, HotelService hotelService) {
        int choice;

        do {
            System.out.println("""
                    HOTEL OPERATIONS
                    1. Add a Hotel
                    2. Display a Hotel by Id
                    3. Display All Hotels
                    4. Update a Hotel By Id
                    5. Delete a Hotel By Id
                    0. Return to Main Menu
                    
                    Please choose an option:
                    """);
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    hotelService.createHotel();
                    break;
                case 2:
                    System.out.println(hotelService.findHotelById(getId(input)));
                    break;
                case 3:
                    hotelService.findAllHotels().forEach(System.out::println);
                    System.out.println();
                    break;
                case 4:
                    hotelService.updateHotel(getId(input));
                    System.out.println("Hotel updated successfully.");
                    break;
                case 5:
                    hotelService.deleteHotel(getId(input));
                    break;
                case 0:
                    System.out.println("Returning to main menu.\n");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        } while (choice != 0);
    }

    private static void displayRoomOperations(Scanner input, RoomService roomService) {
        int choice;
        do {
            System.out.println("""
                ROOM OPERATIONS
                1. Add a Room
                2. Display a Room by Id
                3. Display All Rooms
                4. Update a Room By Id
                5. Delete a Room By Id
                0. Return to Main Menu
                
                Please choose an option:
                """);
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    roomService.createRoom();
                    break;
                case 2:
                    System.out.println(roomService.findRoomById(getId(input)));
                    break;
                case 3:
                    roomService.findAllRooms().forEach(System.out::println);
                    System.out.println();
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 0:
                    System.out.println("Returning to main menu.\n");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        } while (choice != 0);
    }

    private static void displayReservationOperations(Scanner input) {
        int choice;
        do {
            System.out.println("""
                RESERVATION OPERATIONS
                1. Create a Reservation
                2. Display a Reservation by Id
                3. Display All Reservations
                4. Update a Reservation By Id
                5. Cancel a Reservation By Id
                0. Return to Main Menu
                
                Please choose an option:
                """);
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 0:
                    System.out.println("Returning to main menu.\n");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        } while (choice != 0);
    }

    private static void displayGuestOperations(Scanner input) {
        int choice;
        do {
            System.out.println("""
                GUEST OPERATIONS
                1. Add a Guest
                2. Display a Guest by Id
                3. Display All Guests
                4. Update a Guest By Id
                5. Delete a Guest By Id
                0. Return to Main Menu
                
                Please choose an option:
                """);
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 0:
                    System.out.println("Returning to main menu.\n");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        } while (choice != 0);
    }

    private static Long getId(Scanner input) {
        System.out.println("Please enter an ID:");
        Long id = input.nextLong();
        input.nextLine();

        return id;
    }
}
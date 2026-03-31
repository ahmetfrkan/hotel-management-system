package com.tpe.service;

import com.tpe.entity.Hotel;
import com.tpe.entity.Room;
import com.tpe.exception.RoomNotFoundException;
import com.tpe.repository.RoomRepository;

import java.util.List;
import java.util.Scanner;

public class RoomService {
    private final Scanner input = new Scanner(System.in);
    private final RoomRepository roomRepository;
    private final HotelService hotelService;

    public RoomService(RoomRepository roomRepository, HotelService hotelService) {
        this.roomRepository = roomRepository;
        this.hotelService = hotelService;
    }

    public void createRoom() {
        Hotel matchingHotel = pickHotelFromAllHotels();

        Room room = new Room();

        System.out.println("Enter room number:");
        room.setNumber(input.nextLine());

        System.out.println("Enter room capacity:");
        room.setCapacity(input.nextInt());
        input.nextLine();

        room.setHotel(matchingHotel);

        roomRepository.save(room);
    }



    public Room findRoomById(Long id) {
        Room foundRoom = roomRepository.findById(id);

        if (foundRoom == null) {
            throw new RoomNotFoundException("No room found with given ID: " + id);
        }

        return foundRoom;
    }

    public List<Room> findAllRooms() {
        Hotel matchingHotel = pickHotelFromAllHotels();
        List<Room> foundRooms = roomRepository.findAllBelongingToHotel(matchingHotel);

        if (foundRooms.isEmpty()) {
            throw new RoomNotFoundException("No rooms found for given hotel.");
        }

        return foundRooms;
    }

    private Hotel pickHotelFromAllHotels() {
        List<Hotel> hotels = hotelService.findAllHotels();
        hotels.forEach(System.out::println);

        System.out.println("Please choose a hotel by entering its ID:");
        Long choice = input.nextLong();
        input.nextLine();

        Hotel matchingHotel = null;

        for (Hotel h : hotels) {
            if (h.getId().equals(choice)) {
                matchingHotel = h;
                break;
            }
        }

        if (matchingHotel == null) {
            throw new RuntimeException("No hotels found with given ID.");
        }

        return matchingHotel;
    }
}
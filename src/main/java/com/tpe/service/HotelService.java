package com.tpe.service;

import com.tpe.entity.Hotel;
import com.tpe.exception.HotelNotFoundException;
import com.tpe.repository.HotelRepository;

import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class HotelService {

    private final Scanner input = new Scanner(System.in);
    private final HotelRepository hotelRepository;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    public void createHotel() {
        Hotel hotel = new Hotel();

        System.out.println("Enter hotel name:");
        hotel.setName(input.nextLine());

        System.out.println("Enter hotel location:");
        hotel.setLocation(input.nextLine());

        hotelRepository.save(hotel);

    }

    public Hotel findHotelById(Long id) {
        Hotel foundHotel = hotelRepository.findById(id);

        if (foundHotel == null) {
            throw new HotelNotFoundException("No hotel found with given ID: " + id);
        }

        return foundHotel;
    }

    public List<Hotel> findAllHotels() {
        List<Hotel> foundHotels = hotelRepository.findAll();
        if (foundHotels.isEmpty()) {
            throw new HotelNotFoundException("No hotels found.");
        }

        return foundHotels;
    }

    public void updateHotel(Long id) {
        Hotel existingHotel = findHotelById(id);

        System.out.println("Enter new name for hotel: " + existingHotel.getName());
        existingHotel.setName(input.nextLine());

        System.out.println("Enter new location for hotel: " + existingHotel.getLocation());
        existingHotel.setLocation(input.nextLine());

        hotelRepository.update(existingHotel);
    }

    public void deleteHotel(Long id) {
        Hotel existingHotel = findHotelById(id);

        System.out.println("You are about to delete hotel: " + existingHotel.getName() + ". Are you sure?: [y/N]");
        String choice = input.nextLine();

        if (Objects.equals(choice, "y") || Objects.equals(choice, "Y")) {
            hotelRepository.delete(existingHotel);
        } else {
            System.out.println("Deletion canceled. Returning to hotel menu.\n");
        }
    }
}
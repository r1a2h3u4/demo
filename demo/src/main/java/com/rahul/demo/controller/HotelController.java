package com.rahul.demo.controller;

import com.rahul.demo.Model.Room;
import com.rahul.demo.Repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/hotel")
public class HotelController {

    @Autowired
    private RoomRepository roomRepository;

    // Add a new room
    @PostMapping("/addRoom")
    public String addRoom(@RequestBody Room room) {
        roomRepository.save(room);
        return "Room added successfully: " + room.getRoomId();
    }

    // View all rooms
    @GetMapping("/allRooms")
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    // Book a room
    @PutMapping("/book/{roomId}")
    public String bookRoom(@PathVariable int roomId, @RequestParam String guestName) {
        Optional<Room> roomOpt = roomRepository.findById(roomId);
        if (roomOpt.isPresent()) {
            Room room = roomOpt.get();
            if (!room.isBooked()) {
                room.setBooked(true);
                room.setGuestName(guestName);
                roomRepository.save(room);
                return "Room " + roomId + " booked successfully for " + guestName;
            }
            return "Room already booked!";
        }
        return "Room not found!";
    }

    // Cancel booking
    @PutMapping("/cancel/{roomId}")
    public String cancelBooking(@PathVariable int roomId) {
        Optional<Room> roomOpt = roomRepository.findById(roomId);
        if (roomOpt.isPresent()) {
            Room room = roomOpt.get();
            if (room.isBooked()) {
                room.setBooked(false);
                room.setGuestName(null);
                roomRepository.save(room);
                return "Booking canceled for Room " + roomId;
            }
            return "Room not booked!";
        }
        return "Room not found!";
    }

    // Delete a room
    @DeleteMapping("/delete/{roomId}")
    public String deleteRoom(@PathVariable int roomId) {
        if (roomRepository.existsById(roomId)) {
            roomRepository.deleteById(roomId);
            return "Room " + roomId + " deleted successfully!";
        }
        return "Room not found!";
    }
}

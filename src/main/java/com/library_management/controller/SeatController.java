package com.library_management.controller;

import com.library_management.entity.Seat;
import com.library_management.service.SeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/seats")
public class SeatController {

    @Autowired
    private SeatService seatService;

    // Create seat
    @PostMapping
    public Seat createSeat(@RequestParam int seatNumber) {
        return seatService.createSeat(seatNumber);
    }
    @PostMapping("/create-multiple")
    public List<Seat> createMultipleSeats(@RequestParam int count) {
        return seatService.createMultipleSeats(count);
    }
    @GetMapping("/available")
    public List<Seat> getAvailableSeats() {
        return seatService.getAvailableSeats();
    }

    // Get all seats
    @GetMapping
    public List<Seat> getAllSeats() {
        return seatService.getAllSeats();
    }
}
package com.library_management.service;

import com.library_management.entity.Seat;
import com.library_management.entity.SeatStatus;
import com.library_management.repository.SeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;


@Service
public class SeatService {

    @Autowired
    private SeatRepository seatRepository;

    // Create seat
    public Seat createSeat(int seatNumber) {
        Seat seat = new Seat();
        seat.setSeatNumber(seatNumber);
        seat.setStatus(SeatStatus.AVAILABLE);

        return seatRepository.save(seat);
    }
    public List<Seat> createMultipleSeats(int count) {

        List<Seat> seats = new ArrayList<>();

        for (int i = 1; i <= count; i++) {

            Seat seat = new Seat();
            seat.setSeatNumber(i);
            seat.setStatus(SeatStatus.AVAILABLE);

            seats.add(seat);
        }

        return seatRepository.saveAll(seats);
    }

    // Get all seats
    public List<Seat> getAllSeats() {
        return seatRepository.findAll();
    }
    public List<Seat> getAvailableSeats() {
        return seatRepository.findByStatus(SeatStatus.AVAILABLE);
    }
}
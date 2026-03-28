package com.sakshi.room_booking_system.controller;

import com.sakshi.room_booking_system.dto.AvailabilityResponse;
import com.sakshi.room_booking_system.entity.Booking;
import com.sakshi.room_booking_system.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public Booking createBooking(@RequestBody Booking booking){
        return bookingService.createBooking(booking);
    }

    @GetMapping
    public List<Booking> getAllBookings(){
        return bookingService.getAllBookings();
    }

    @GetMapping("/room/{roomId}")
    public List<Booking> getBookingsByRoom(@PathVariable Long roomId){
        return bookingService.getBookingsByRoom(roomId);
    }

    @DeleteMapping("/{bookingId}")
    public String CancelBooking(@PathVariable Long bookingId){
        bookingService.cancelBooking(bookingId);
        return "Your booking is cancelled successfully!";
    }

    @GetMapping("/availability")
    public AvailabilityResponse checkAvailability(
            @RequestParam Long roomId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime
    ) {
        return bookingService.checkAvailability(roomId, startTime, endTime);
    }
}

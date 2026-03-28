package com.sakshi.room_booking_system.service;

import com.sakshi.room_booking_system.dto.AvailabilityResponse;
import com.sakshi.room_booking_system.entity.Booking;
import com.sakshi.room_booking_system.entity.BookingEvent;
import com.sakshi.room_booking_system.exception.BookingConflictException;
import com.sakshi.room_booking_system.repository.BookingRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepo bookingRepo;
    private final RestTemplate restTemplate;
    private final KafkaProducerService kafkaProducerService;

    @Transactional
    public Booking createBooking(Booking booking){
        //before booking verify if room exists
        String url = "http://room-service:8092/api/rooms/" + booking.getRoomId();

        try {
            restTemplate.getForObject(url, Object.class);
        } catch (Exception e) {
            throw new RuntimeException("Room does not exist!");
        }

        //check for overlapping bookings
        List<Booking> conflicts = bookingRepo.findByRoomIdAndStartTimeLessThanAndEndTimeGreaterThan(
                booking.getRoomId(),
                booking.getEndTime(),
                booking.getStartTime()
        );

        if (!conflicts.isEmpty()){
            throw new BookingConflictException("Room is already booked for this time slot! Please try again");
        }

        //save booking
        Booking saved = bookingRepo.save(booking);

        kafkaProducerService.sendBookingEvent(
                new BookingEvent(saved.getId(), saved.getRoomId(), "CREATED")
        );

        return saved;
    }

    public List<Booking> getAllBookings(){
        return bookingRepo.findAll();
    }

    public List<Booking> getBookingsByRoom(Long roomId){
        return bookingRepo.findAll()
                .stream()
                .filter(b -> b.getRoomId().equals(roomId))
                .toList();
    }

    @Transactional
    public void cancelBooking(Long bookingId){
        if (!bookingRepo.existsById(bookingId)){
            throw new RuntimeException("Booking not found");
        }
        bookingRepo.deleteById(bookingId);
    }

    @Transactional
    public AvailabilityResponse checkAvailability(Long roomId, LocalDateTime start, LocalDateTime end){

        var conflicts = bookingRepo
                .findByRoomIdAndStartTimeLessThanAndEndTimeGreaterThan(
                        roomId,
                        end,
                        start
                );

        if (conflicts.isEmpty()){
            return new AvailabilityResponse(true, "Room is available to book");
        } else {
            return new AvailabilityResponse(false, "Room is NOT available to book, please try again!");
        }
    }
}

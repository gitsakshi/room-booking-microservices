package com.sakshi.room_booking_system.repository;

import com.sakshi.room_booking_system.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import jakarta.persistence.LockModeType;

import java.time.LocalDateTime;
import java.util.List;

public interface BookingRepo extends JpaRepository<Booking, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    List<Booking> findByRoomIdAndStartTimeLessThanAndEndTimeGreaterThan(
            Long RoomId,
            LocalDateTime endTime,
            LocalDateTime startTime
    );
}

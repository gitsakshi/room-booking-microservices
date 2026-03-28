package com.sakshi.room_service.service;

import com.sakshi.room_service.entity.BookingEvent;
import com.sakshi.room_service.entity.Room;
import com.sakshi.room_service.repository.RoomRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepo roomRepo;

    public Room addRoom(Room room){
        return roomRepo.save(room);
    }

    public List<Room> getAllRooms(){
        return roomRepo.findAll();
    }

    public Room getRoomById(Long id){
        return roomRepo.findById(id)
                .orElseThrow(()-> new RuntimeException("Room not found!"));
    }

    @KafkaListener(topics = "booking-topic", groupId = "room-group")
    public void consumeBookingEvent(String event) {
        System.out.println("Received booking event: " + event);
    }
}

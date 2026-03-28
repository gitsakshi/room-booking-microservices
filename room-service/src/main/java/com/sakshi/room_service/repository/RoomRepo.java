package com.sakshi.room_service.repository;

import com.sakshi.room_service.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepo extends JpaRepository<Room, Long> {
}

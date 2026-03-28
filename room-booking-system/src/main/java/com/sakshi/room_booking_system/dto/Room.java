package com.sakshi.room_booking_system.dto;

import lombok.Data;

@Data
public class Room {
    private Long id;
    private String name;
    private String type;
    private int capacity;
}

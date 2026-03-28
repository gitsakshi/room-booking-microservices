package com.sakshi.room_service.kafka;

import com.sakshi.room_service.entity.BookingEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class BookingEventConsumer {

    @KafkaListener(topics = "booking-topic", groupId = "room-group")
    public void consumeBookingEvent(String event) {
        System.out.println("🔥 Received booking event: " + event);
    }
}

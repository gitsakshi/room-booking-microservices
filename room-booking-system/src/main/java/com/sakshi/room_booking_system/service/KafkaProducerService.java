package com.sakshi.room_booking_system.service;

import com.sakshi.room_booking_system.entity.BookingEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public void sendBookingEvent(BookingEvent event){
        kafkaTemplate.send("booking-topic", event.toString());
    }
}

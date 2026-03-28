package com.sakshi.room_booking_system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableKafka
@EnableFeignClients
@SpringBootApplication
public class RoomBookingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(RoomBookingSystemApplication.class, args);
	}

}

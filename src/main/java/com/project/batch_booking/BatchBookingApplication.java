package com.project.batch_booking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
//@EntityScan("com.project.batch_booking.entity")
//@EnableJpaRepositories("com.project.batch_booking.repository")
public class BatchBookingApplication {

	public static void main(String[] args) {
		SpringApplication.run(BatchBookingApplication.class, args);
	}

}

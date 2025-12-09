package com.example.model;

import java.time.Instant;
import java.util.List;

public record BookingRequest(String reservationId, String showId,
		List<String> seatIds , String userIds , Instant timestamp, Long amount) {
	
	

}

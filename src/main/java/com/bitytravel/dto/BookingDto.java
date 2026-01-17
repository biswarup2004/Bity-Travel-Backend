package com.bitytravel.dto;

import com.bitytravel.entity.Booking;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BookingDto {
    private Long bookingId;
    private Long userId;
    private Long destinationId;
    private String destinationName;
    private LocalDateTime bookingDate;
    private LocalDate travelDate;
    private int numberOfPersons;
    private BigDecimal totalPrice;
    private Booking.BookingStatus status;
}

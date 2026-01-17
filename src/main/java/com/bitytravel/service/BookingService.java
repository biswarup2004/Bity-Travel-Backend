package com.bitytravel.service;

import com.bitytravel.dto.BookingDto;
import com.bitytravel.entity.Booking;
import com.bitytravel.entity.Destination;
import com.bitytravel.entity.User;
import com.bitytravel.repository.BookingRepository;
import com.bitytravel.repository.DestinationRepository;
import com.bitytravel.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final DestinationRepository destinationRepository;
    private final UserRepository userRepository;

    public BookingDto createBooking(BookingDto dto) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Destination destination = destinationRepository.findById(dto.getDestinationId())
                .orElseThrow(() -> new RuntimeException("Destination not found"));

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setDestination(destination);
        booking.setBookingDate(LocalDateTime.now());
        booking.setTravelDate(dto.getTravelDate());
        booking.setNumberOfPersons(dto.getNumberOfPersons());
        booking.setStatus(Booking.BookingStatus.PENDING);
        
        // Calculate total price
        BigDecimal totalPrice = destination.getPrice().multiply(BigDecimal.valueOf(dto.getNumberOfPersons()));
        booking.setTotalPrice(totalPrice);

        Booking saved = bookingRepository.save(booking);
        return mapToDto(saved);
    }

    public List<BookingDto> getUserBookings() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return bookingRepository.findByUser(user).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public List<BookingDto> getAllBookings() {
        return bookingRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public void cancelBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        
        // Check if the user is authorized to cancel (either owner or admin)
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email).orElseThrow();
        
        if (!booking.getUser().getId().equals(user.getId()) && user.getRole() != User.Role.ADMIN) {
            throw new RuntimeException("Not authorized to cancel this booking");
        }

        booking.setStatus(Booking.BookingStatus.CANCELLED);
        bookingRepository.save(booking);
    }

    private BookingDto mapToDto(Booking booking) {
        return BookingDto.builder()
                .bookingId(booking.getBookingId())
                .userId(booking.getUser().getId())
                .destinationId(booking.getDestination().getId())
                .destinationName(booking.getDestination().getName())
                .bookingDate(booking.getBookingDate())
                .travelDate(booking.getTravelDate())
                .numberOfPersons(booking.getNumberOfPersons())
                .totalPrice(booking.getTotalPrice())
                .status(booking.getStatus())
                .build();
    }
}

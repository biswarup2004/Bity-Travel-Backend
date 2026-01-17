package com.bitytravel.config;

import com.bitytravel.entity.Booking;
import com.bitytravel.entity.Destination;
import com.bitytravel.entity.User;
import com.bitytravel.repository.BookingRepository;
import com.bitytravel.repository.DestinationRepository;
import com.bitytravel.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final DestinationRepository destinationRepository;
    private final BookingRepository bookingRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        if (userRepository.count() > 0) {
            log.info("Database already seeded. Skipping data initialization.");
            return;
        }

        log.info("Starting data seeding...");

        // 1. Create Users
        User admin = new User();
        admin.setName("Admin User");
        admin.setEmail("admin@bitytravel.com");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setRole(User.Role.ADMIN);

        User customer = new User();
        customer.setName("John Doe");
        customer.setEmail("user@bitytravel.com");
        customer.setPassword(passwordEncoder.encode("user123"));
        customer.setRole(User.Role.USER);

        userRepository.saveAll(List.of(admin, customer));
        log.info("Users seeded: Admin and Customer created.");

        // 2. Create Destinations
        Destination paris = new Destination();
        paris.setName("Paris Getaway");
        paris.setDescription(
                "Experience the romance of Paris with this 3-day tour including a river cruise and Eiffel Tower visit.");
        paris.setPrice(new BigDecimal("1500.00"));
        paris.setDuration("3 Days 2 Nights");
        paris.setLocation("Paris, France");
        paris.setAvailability(true);

        Destination tokyo = new Destination();
        tokyo.setName("Tokyo Adventure");
        tokyo.setDescription("Explore the vibrant streets of Tokyo, visit ancient temples, and taste authentic sushi.");
        tokyo.setPrice(new BigDecimal("2500.00"));
        tokyo.setDuration("7 Days 6 Nights");
        tokyo.setLocation("Tokyo, Japan");
        tokyo.setAvailability(true);

        Destination nyc = new Destination();
        nyc.setName("New York City Break");
        nyc.setDescription(
                "The city that never sleeps! Enjoy Broadway shows, Central Park, and the Statue of Liberty.");
        nyc.setPrice(new BigDecimal("2000.00"));
        nyc.setDuration("5 Days 4 Nights");
        nyc.setLocation("New York, USA");
        nyc.setAvailability(true);


        destinationRepository.saveAll(List.of(paris, tokyo, nyc));
        log.info("Destinations seeded: Paris, Tokyo, and NYC created.");

        // 3. Create Bookings
        Booking booking1 = new Booking();
        booking1.setUser(customer);
        booking1.setDestination(paris);
        booking1.setBookingDate(LocalDateTime.now().minusDays(2));
        booking1.setTravelDate(LocalDate.now().plusWeeks(2));
        booking1.setNumberOfPersons(2);
        booking1.setTotalPrice(paris.getPrice().multiply(new BigDecimal("2")));
        booking1.setStatus(Booking.BookingStatus.CONFIRMED);

        bookingRepository.save(booking1);
        log.info("Bookings seeded: Sample booking for John Doe created.");

        log.info("Data seeding completed successfully.");
    }
}

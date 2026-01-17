package com.bitytravel.service;

import com.bitytravel.dto.DestinationDto;
import com.bitytravel.entity.Destination;
import com.bitytravel.repository.DestinationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DestinationServiceTest {

    @Mock
    private DestinationRepository destinationRepository;

    @InjectMocks
    private DestinationService destinationService;

    private Destination destination;
    private DestinationDto destinationDto;

    @BeforeEach
    void setUp() {
        destination = new Destination(1L, "Paris", "City of Love", new BigDecimal("1500.00"), "5 Days", "France", true);
        destinationDto = new DestinationDto(1L, "Paris", "City of Love", new BigDecimal("1500.00"), "5 Days", "France", true);
    }

    @Test
    void getAllDestinations_ShouldReturnList() {
        when(destinationRepository.findAll()).thenReturn(Collections.singletonList(destination));

        List<DestinationDto> result = destinationService.getAllDestinations();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Paris", result.get(0).getName());
    }

    @Test
    void getDestinationById_ShouldReturnDestination() {
        when(destinationRepository.findById(1L)).thenReturn(Optional.of(destination));

        DestinationDto result = destinationService.getDestinationById(1L);

        assertNotNull(result);
        assertEquals("Paris", result.getName());
    }

    @Test
    void createDestination_ShouldReturnSavedDestination() {
        when(destinationRepository.save(any(Destination.class))).thenReturn(destination);

        DestinationDto result = destinationService.createDestination(destinationDto);

        assertNotNull(result);
        assertEquals("Paris", result.getName());
    }
}

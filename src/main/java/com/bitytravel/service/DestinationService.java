package com.bitytravel.service;

import com.bitytravel.dto.DestinationDto;
import com.bitytravel.entity.Destination;
import com.bitytravel.repository.DestinationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DestinationService {

    private final DestinationRepository destinationRepository;

    public List<DestinationDto> getAllDestinations() {
        return destinationRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public DestinationDto getDestinationById(Long id) {
        Destination destination = destinationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Destination not found with id: " + id));
        return mapToDto(destination);
    }

    public List<DestinationDto> searchDestinations(String location, BigDecimal maxPrice) {
        return destinationRepository.searchDestinations(location, maxPrice).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public DestinationDto createDestination(DestinationDto dto) {
        Destination destination = mapToEntity(dto);
        Destination saved = destinationRepository.save(destination);
        return mapToDto(saved);
    }

    public DestinationDto updateDestination(Long id, DestinationDto dto) {
        Destination existing = destinationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Destination not found with id: " + id));

        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        existing.setPrice(dto.getPrice());
        existing.setDuration(dto.getDuration());
        existing.setLocation(dto.getLocation());
        existing.setAvailability(dto.isAvailability());

        Destination updated = destinationRepository.save(existing);
        return mapToDto(updated);
    }

    public void deleteDestination(Long id) {
        if (!destinationRepository.existsById(id)) {
            throw new RuntimeException("Destination not found with id: " + id);
        }
        destinationRepository.deleteById(id);
    }

    private DestinationDto mapToDto(Destination destination) {
        return DestinationDto.builder()
                .id(destination.getId())
                .name(destination.getName())
                .description(destination.getDescription())
                .price(destination.getPrice())
                .duration(destination.getDuration())
                .location(destination.getLocation())
                .availability(destination.isAvailability())
                .build();
    }

    private Destination mapToEntity(DestinationDto dto) {
        Destination destination = new Destination();
        destination.setName(dto.getName());
        destination.setDescription(dto.getDescription());
        destination.setPrice(dto.getPrice());
        destination.setDuration(dto.getDuration());
        destination.setLocation(dto.getLocation());
        destination.setAvailability(dto.isAvailability());
        return destination;
    }
}

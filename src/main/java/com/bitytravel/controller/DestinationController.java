package com.bitytravel.controller;

import com.bitytravel.dto.DestinationDto;
import com.bitytravel.service.DestinationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/destinations")
@RequiredArgsConstructor
public class DestinationController {

    private final DestinationService destinationService;

    @GetMapping
    public ResponseEntity<List<DestinationDto>> getAllDestinations() {
        return ResponseEntity.ok(destinationService.getAllDestinations());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DestinationDto> getDestinationById(@PathVariable Long id) {
        return ResponseEntity.ok(destinationService.getDestinationById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<DestinationDto>> searchDestinations(
            @RequestParam(required = false) String location,
            @RequestParam(required = false) BigDecimal maxPrice
    ) {
        return ResponseEntity.ok(destinationService.searchDestinations(location, maxPrice));
    }

    // Admin only endpoints (secured by SecurityConfig)
    @PostMapping
    public ResponseEntity<DestinationDto> createDestination(@RequestBody DestinationDto dto) {
        return ResponseEntity.ok(destinationService.createDestination(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DestinationDto> updateDestination(
            @PathVariable Long id,
            @RequestBody DestinationDto dto
    ) {
        return ResponseEntity.ok(destinationService.updateDestination(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDestination(@PathVariable Long id) {
        destinationService.deleteDestination(id);
        return ResponseEntity.noContent().build();
    }
}

package com.bitytravel.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DestinationDto {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private String duration;
    private String location;
    private boolean availability;
}

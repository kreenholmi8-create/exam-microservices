package ru.rksp.kolmykovanatasa.processor.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class EventDto {
    private String licensePlate;
    private String brand;
    private String model;
    private Integer manufactureYear;
    private LocalDateTime eventDate;
}
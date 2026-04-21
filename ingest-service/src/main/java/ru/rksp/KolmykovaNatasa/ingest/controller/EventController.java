package ru.rksp.kolmykovanatasa.ingest.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.rksp.kolmykovanatasa.ingest.dto.EventDto;
import ru.rksp.kolmykovanatasa.ingest.service.EventProducerService;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
public class EventController {

    private final EventProducerService eventProducerService;

    @PostMapping
    public ResponseEntity<Void> receiveEvent(@RequestBody @Valid EventDto event) {
        eventProducerService.sendEventToQueue(event);
        return ResponseEntity.accepted().build();
    }
}
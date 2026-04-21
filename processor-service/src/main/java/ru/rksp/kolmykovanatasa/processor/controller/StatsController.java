package ru.rksp.kolmykovanatasa.processor.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.rksp.kolmykovanatasa.processor.repository.CarEventRepository;
import ru.rksp.kolmykovanatasa.processor.service.ClickHouseService;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/events/count")
@RequiredArgsConstructor
public class StatsController {

    private final CarEventRepository carEventRepository;
    private final ClickHouseService clickHouseService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> getEventCount() {
        long count = carEventRepository.count();
        LocalDateTime now = LocalDateTime.now();

        clickHouseService.saveEventCount(now, count);

        Map<String, Object> response = new HashMap<>();
        response.put("record_date_time", now);
        response.put("record_count", count);

        return ResponseEntity.ok(response);
    }
}
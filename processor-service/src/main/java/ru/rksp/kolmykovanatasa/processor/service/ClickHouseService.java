package ru.rksp.kolmykovanatasa.processor.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class ClickHouseService {

    private final JdbcTemplate clickHouseJdbcTemplate;

    public void saveEventCount(LocalDateTime dateTime, long count) {
        String sql = "INSERT INTO event_aggregates (record_date_time, record_count) VALUES (?, ?)";
        clickHouseJdbcTemplate.update(sql, dateTime, count);
        log.info("Записано в ClickHouse: дата={}, количество={}", dateTime, count);
    }
}
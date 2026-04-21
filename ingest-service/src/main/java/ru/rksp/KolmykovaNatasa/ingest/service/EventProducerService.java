package ru.rksp.kolmykovanatasa.ingest.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import ru.rksp.kolmykovanatasa.ingest.config.RabbitMQConfig;
import ru.rksp.kolmykovanatasa.ingest.dto.EventDto;

@Slf4j
@Service
@RequiredArgsConstructor
public class EventProducerService {

    private final RabbitTemplate rabbitTemplate;

    public void sendEventToQueue(EventDto event) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.EVENTS_RAW_QUEUE, event);
        log.info("Отправлено событие в очередь {}: {}", RabbitMQConfig.EVENTS_RAW_QUEUE, event);
    }
}
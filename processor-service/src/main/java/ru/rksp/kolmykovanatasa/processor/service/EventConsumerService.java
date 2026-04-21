package ru.rksp.kolmykovanatasa.processor.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import ru.rksp.kolmykovanatasa.processor.dto.EventDto;
import ru.rksp.kolmykovanatasa.processor.entity.CarEventEntity;
import ru.rksp.kolmykovanatasa.processor.repository.CarEventRepository;

@Slf4j
@Service
@RequiredArgsConstructor
public class EventConsumerService {

    private final CarEventRepository carEventRepository;

    @RabbitListener(queues = "events.raw")
    public void consumeEvent(EventDto event) {
        log.info("Получено событие из очереди: {}", event);

        CarEventEntity entity = new CarEventEntity();
        entity.setLicensePlate(event.getLicensePlate());
        entity.setBrand(event.getBrand());
        entity.setModel(event.getModel());
        entity.setManufactureYear(event.getManufactureYear());
        entity.setEventDate(event.getEventDate());

        carEventRepository.save(entity);
        log.info("Событие сохранено в PostgreSQL: {}", entity);
    }
}
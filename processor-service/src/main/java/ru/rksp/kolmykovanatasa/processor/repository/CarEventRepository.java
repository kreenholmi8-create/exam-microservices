package ru.rksp.kolmykovanatasa.processor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.rksp.kolmykovanatasa.processor.entity.CarEventEntity;

@Repository
public interface CarEventRepository extends JpaRepository<CarEventEntity, Long> {
}
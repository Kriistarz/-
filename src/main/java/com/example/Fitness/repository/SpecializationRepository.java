package com.example.Fitness.repository;

import com.example.Fitness.model.Specialization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Репозиторий для управления справочником специализаций.
 *
 * <p>Класс предоставляет доступ к данным о направлениях тренировок
 */
@Repository
public interface SpecializationRepository extends JpaRepository<Specialization, Long> { }
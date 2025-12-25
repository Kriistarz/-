package com.example.Fitness.repository;
import com.example.Fitness.model.Coach;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Репозиторий для управления данными тренеров.
 *
 * <p>Обеспечивает доступ к таблице "coaches"
 */
@Repository
public interface CoachRepository extends JpaRepository<Coach, Long> {}
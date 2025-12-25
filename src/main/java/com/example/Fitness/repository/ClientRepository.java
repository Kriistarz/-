package com.example.Fitness.repository;

import com.example.Fitness.model.Client;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Репозиторий для управления данными клиентов.
 *
 * <p>Предоставляет методы для стандартных CRUD операций и кастомный поиск
 * по частичному совпадению ФИО.
 */
@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    /**
     * Выполняет поиск клиентов по частичному совпадению ФИО.
     *
     * @param keyword текст поискового запроса
     * @return список найденных клиентов, чьи ФИО содержат keyword (без учета регистра)
     */
    @Query("SELECT c FROM Client c WHERE LOWER(c.full_name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Client> searchByKeyword(@Param("keyword") String keyword);
}
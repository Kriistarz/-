package com.example.Fitness.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

/**
 * Представляет специализацию или направление тренировок в фитнес-клубе.
 *
 * <p>Класс сопоставляется с таблицей "specializations" и служит справочником
 * доступных видов активностей (например, Йога, Бокс, Плавание).
 */
@Entity
@Table(name = "specializations")
public class Specialization {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long specialization_number;

    @NotBlank(message = "Название специализации не может быть пустым")
    private String name;

    /** Пустой конструктор для JPA. */
    public Specialization() {}

    public Long getSpecialization_number() {
        return specialization_number;
    }

    public void setSpecialization_number(Long id) {
        this.specialization_number = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
package com.example.Fitness.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

/**
 * Представляет сущность тренера фитнес-клуба.
 *
 * <p>Класс сопоставляется с таблицей "coaches" и содержит информацию о сотруднике,
 * его контактные данные и профессиональную специализацию.
 */
@Entity
@Table(name = "coaches")
public class Coach {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long coach_number;

    @NotBlank(message = "ФИО тренера не может быть пустым")
    private String full_name;

    @ManyToOne
    @JoinColumn(name = "specialization_number")
    private Specialization specialization;

    private String phone;

    private String email;

    /** Пустой конструктор для JPA. */
    public Coach() {}

    public Long getCoach_number() {
        return coach_number;
    }

    public void setCoach_number(Long id) {
        this.coach_number = id;
    }

    public String getFull_name() {
        return full_name;
    }

    public void setFull_name(String full_name) {
        this.full_name = full_name;
    }

    public Specialization getSpecialization() {
        return specialization;
    }

    public void setSpecialization(Specialization spec) {
        this.specialization = spec;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
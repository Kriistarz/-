package com.example.Fitness.model;

import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

/**
 * Представляет сущность клиента фитнес-клуба.
 *
 * <p>Класс сопоставляется с таблицей "clients" в базе данных и содержит
 * персональную информацию, контактные данные и выбранное направление тренировок.
 */
@Entity
@Table(name = "clients")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long client_number;

    @NotBlank(message = "ФИО обязательно для заполнения")
    private String full_name;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate birth_date;

    private String phone;

    private String email;

    @ManyToOne
    @JoinColumn(name = "specialization_id")
    private Specialization specialization;

    /** Пустой конструктор, необходимый для JPA. */
    public Client() {}

    public Specialization getSpecialization() {
        return specialization;
    }

    public void setSpecialization(Specialization specialization) {
        this.specialization = specialization;
    }

    public Long getClient_number() {
        return client_number;
    }

    public void setClient_number(Long id) {
        this.client_number = id;
    }

    public String getFull_name() {
        return full_name;
    }

    public void setFull_name(String full_name) {
        this.full_name = full_name;
    }

    public LocalDate getBirth_date() {
        return birth_date;
    }

    public void setBirth_date(LocalDate date) {
        this.birth_date = date;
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
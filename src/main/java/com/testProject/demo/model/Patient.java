package com.testProject.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "patients")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Patient {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false)
    private String species; // Вид животного (кот, собака, и т.д.)
    
    @Column(nullable = false)
    private String breed; // Порода
    
    @Column(nullable = false)
    private Integer age; // Возраст
    
    @Column(nullable = false)
    private String ownerName; // ФИО владельца
    
    @Column(nullable = false)
    private String ownerPhone; // Телефон владельца
    
    @Column(nullable = false)
    private String ownerEmail; // Email владельца
    
    @Column(name = "registration_date")
    private LocalDate registrationDate; // Дата регистрации
    
    @Column(columnDefinition = "TEXT")
    private String notes; // Примечания
    
    @PrePersist
    protected void onCreate() {
        if (registrationDate == null) {
            registrationDate = LocalDate.now();
        }
    }
}

package com.testProject.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "appointments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Appointment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;
    
    @Column(nullable = false)
    private String veterinarian; // ФИО ветеринара
    
    @Column(nullable = false)
    private LocalDate appointmentDate; // Дата приема
    
    @Column(nullable = false)
    private LocalTime appointmentTime; // Время приема
    
    @Column(nullable = false, length = 50)
    @Enumerated(EnumType.STRING)
    private AppointmentStatus status; // Статус (SCHEDULED, COMPLETED, CANCELLED)
    
    @Column(columnDefinition = "TEXT")
    private String notes; // Примечания к приему
    
    @Column(name = "created_at")
    private LocalDate createdAt;
    
    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDate.now();
        }
    }
}

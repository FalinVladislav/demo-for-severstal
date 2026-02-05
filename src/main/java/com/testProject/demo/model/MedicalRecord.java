package com.testProject.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "medical_records")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MedicalRecord {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "appointment_id", nullable = true)
    private Appointment appointment;
    
    @Column(nullable = false)
    private LocalDate recordDate; // Дата записи
    
    @Column(nullable = false)
    private String veterinarian; // ФИО ветеринара
    
    @Column(columnDefinition = "TEXT")
    private String diagnosis; // Диагноз
    
    @Column(columnDefinition = "TEXT")
    private String treatment; // Назначенное лечение
    
    @Column(columnDefinition = "TEXT")
    private String prescription; // Рецепт
    
    @Column(columnDefinition = "TEXT")
    private String examNotes; // Заметки об осмотре
    
    @Column(nullable = false, length = 50)
    @Enumerated(EnumType.STRING)
    private RecordType recordType; // Тип записи (CONSULTATION, PROCEDURE, VACCINATION, etc.)
    
    @Column(name = "created_at")
    private LocalDate createdAt;
    
    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDate.now();
        }
        if (recordDate == null) {
            recordDate = LocalDate.now();
        }
    }
}

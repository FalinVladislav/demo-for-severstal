package com.testProject.demo.controller;

import com.testProject.demo.model.MedicalRecord;
import com.testProject.demo.model.Patient;
import com.testProject.demo.model.RecordType;
import com.testProject.demo.service.MedicalRecordService;
import com.testProject.demo.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/medical-records")
@CrossOrigin(origins = "*", maxAge = 3600)
public class MedicalRecordController {
    
    @Autowired
    private MedicalRecordService medicalRecordService;
    
    @Autowired
    private PatientService patientService;
    
    // Получить все медицинские карточки
    @GetMapping
    public ResponseEntity<List<MedicalRecord>> getAllMedicalRecords() {
        List<MedicalRecord> records = medicalRecordService.getAllMedicalRecords();
        return ResponseEntity.ok(records);
    }
    
    // Получить медицинскую карточку по ID
    @GetMapping("/{id}")
    public ResponseEntity<MedicalRecord> getMedicalRecordById(@PathVariable Long id) {
        Optional<MedicalRecord> record = medicalRecordService.getMedicalRecordById(id);
        return record.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    
    // Создать новую медицинскую карточку
    @PostMapping
    public ResponseEntity<MedicalRecord> createMedicalRecord(@RequestBody MedicalRecord medicalRecord) {
        try {
            MedicalRecord createdRecord = medicalRecordService.createMedicalRecord(medicalRecord);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdRecord);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    // Обновить медицинскую карточку
    @PutMapping("/{id}")
    public ResponseEntity<MedicalRecord> updateMedicalRecord(@PathVariable Long id, @RequestBody MedicalRecord recordDetails) {
        try {
            MedicalRecord updatedRecord = medicalRecordService.updateMedicalRecord(id, recordDetails);
            return ResponseEntity.ok(updatedRecord);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    // Удалить медицинскую карточку
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedicalRecord(@PathVariable Long id) {
        Optional<MedicalRecord> record = medicalRecordService.getMedicalRecordById(id);
        if (record.isPresent()) {
            medicalRecordService.deleteMedicalRecord(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
    
    // Получить медицинские карточки пациента
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<MedicalRecord>> getRecordsByPatient(@PathVariable Long patientId) {
        Optional<Patient> patient = patientService.getPatientById(patientId);
        if (patient.isPresent()) {
            List<MedicalRecord> records = medicalRecordService.getRecordsByPatient(patient.get());
            return ResponseEntity.ok(records);
        }
        return ResponseEntity.notFound().build();
    }
    
    // Получить записи по типу
    @GetMapping("/type/{type}")
    public ResponseEntity<List<MedicalRecord>> getRecordsByType(@PathVariable RecordType type) {
        List<MedicalRecord> records = medicalRecordService.getRecordsByType(type);
        return ResponseEntity.ok(records);
    }
    
    // Получить записи по врачу
    @GetMapping("/veterinarian/{veterinarian}")
    public ResponseEntity<List<MedicalRecord>> getRecordsByVeterinarian(@PathVariable String veterinarian) {
        List<MedicalRecord> records = medicalRecordService.getRecordsByVeterinarian(veterinarian);
        return ResponseEntity.ok(records);
    }
    
    // Получить записи за период
    @GetMapping("/date-range")
    public ResponseEntity<List<MedicalRecord>> getRecordsByDateRange(
            @RequestParam String startDate,
            @RequestParam String endDate) {
        try {
            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);
            List<MedicalRecord> records = medicalRecordService.getRecordsByDateRange(start, end);
            return ResponseEntity.ok(records);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}

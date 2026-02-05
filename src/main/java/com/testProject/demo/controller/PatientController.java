package com.testProject.demo.controller;

import com.testProject.demo.model.Patient;
import com.testProject.demo.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin(origins = "*", maxAge = 3600)
public class PatientController {
    
    @Autowired
    private PatientService patientService;
    
    // Получить всех пациентов
    @GetMapping
    public ResponseEntity<List<Patient>> getAllPatients() {
        List<Patient> patients = patientService.getAllPatients();
        return ResponseEntity.ok(patients);
    }
    
    // Получить пациента по ID
    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatientById(@PathVariable Long id) {
        Optional<Patient> patient = patientService.getPatientById(id);
        return patient.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    
    // Создать нового пациента
    @PostMapping
    public ResponseEntity<?> createPatient(@RequestBody Patient patient) {
        try {
            Patient createdPatient = patientService.createPatient(patient);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdPatient);
        } catch (Exception e) {
            System.err.println("Error creating patient: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
    
    // Обновить пациента
    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable Long id, @RequestBody Patient patientDetails) {
        try {
            Patient updatedPatient = patientService.updatePatient(id, patientDetails);
            return ResponseEntity.ok(updatedPatient);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    // Удалить пациента
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        Optional<Patient> patient = patientService.getPatientById(id);
        if (patient.isPresent()) {
            patientService.deletePatient(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
    
    // Поиск по имени
    @GetMapping("/search/name")
    public ResponseEntity<List<Patient>> searchByName(@RequestParam String name) {
        List<Patient> patients = patientService.searchByName(name);
        return ResponseEntity.ok(patients);
    }
    
    // Поиск по владельцу
    @GetMapping("/search/owner")
    public ResponseEntity<List<Patient>> searchByOwnerName(@RequestParam String ownerName) {
        List<Patient> patients = patientService.searchByOwnerName(ownerName);
        return ResponseEntity.ok(patients);
    }
    
    // Поиск по виду животного
    @GetMapping("/search/species")
    public ResponseEntity<List<Patient>> searchBySpecies(@RequestParam String species) {
        List<Patient> patients = patientService.searchBySpecies(species);
        return ResponseEntity.ok(patients);
    }
}

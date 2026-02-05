package com.testProject.demo.service;

import com.testProject.demo.model.Patient;
import com.testProject.demo.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PatientService {
    
    @Autowired
    private PatientRepository patientRepository;
    
    // CRUD операции
    public Patient createPatient(Patient patient) {
        return patientRepository.save(patient);
    }
    
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }
    
    public Optional<Patient> getPatientById(Long id) {
        return patientRepository.findById(id);
    }
    
    public Patient updatePatient(Long id, Patient patientDetails) {
        return patientRepository.findById(id)
                .map(patient -> {
                    patient.setName(patientDetails.getName());
                    patient.setSpecies(patientDetails.getSpecies());
                    patient.setBreed(patientDetails.getBreed());
                    patient.setAge(patientDetails.getAge());
                    patient.setOwnerName(patientDetails.getOwnerName());
                    patient.setOwnerPhone(patientDetails.getOwnerPhone());
                    patient.setOwnerEmail(patientDetails.getOwnerEmail());
                    patient.setNotes(patientDetails.getNotes());
                    return patientRepository.save(patient);
                })
                .orElseThrow(() -> new RuntimeException("Patient not found with id: " + id));
    }
    
    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }
    
    // Поиск по имени
    public List<Patient> searchByName(String name) {
        return patientRepository.findByNameContainingIgnoreCase(name);
    }
    
    // Поиск по владельцу
    public List<Patient> searchByOwnerName(String ownerName) {
        return patientRepository.findByOwnerNameContainingIgnoreCase(ownerName);
    }
    
    // Поиск по виду животного
    public List<Patient> searchBySpecies(String species) {
        return patientRepository.findBySpecies(species);
    }
}

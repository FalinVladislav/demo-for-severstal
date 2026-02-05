package com.testProject.demo.service;

import com.testProject.demo.model.MedicalRecord;
import com.testProject.demo.model.Patient;
import com.testProject.demo.model.RecordType;
import com.testProject.demo.repository.MedicalRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class MedicalRecordService {
    
    @Autowired
    private MedicalRecordRepository medicalRecordRepository;
    
    // CRUD операции
    public MedicalRecord createMedicalRecord(MedicalRecord medicalRecord) {
        return medicalRecordRepository.save(medicalRecord);
    }
    
    public List<MedicalRecord> getAllMedicalRecords() {
        return medicalRecordRepository.findAll();
    }
    
    public Optional<MedicalRecord> getMedicalRecordById(Long id) {
        return medicalRecordRepository.findById(id);
    }
    
    public MedicalRecord updateMedicalRecord(Long id, MedicalRecord recordDetails) {
        return medicalRecordRepository.findById(id)
                .map(record -> {
                    record.setPatient(recordDetails.getPatient());
                    record.setAppointment(recordDetails.getAppointment());
                    record.setVeterinarian(recordDetails.getVeterinarian());
                    record.setDiagnosis(recordDetails.getDiagnosis());
                    record.setTreatment(recordDetails.getTreatment());
                    record.setPrescription(recordDetails.getPrescription());
                    record.setExamNotes(recordDetails.getExamNotes());
                    record.setRecordType(recordDetails.getRecordType());
                    return medicalRecordRepository.save(record);
                })
                .orElseThrow(() -> new RuntimeException("Medical record not found with id: " + id));
    }
    
    public void deleteMedicalRecord(Long id) {
        medicalRecordRepository.deleteById(id);
    }
    
    // Получить медицинские карточки пациента
    public List<MedicalRecord> getRecordsByPatient(Patient patient) {
        return medicalRecordRepository.findByPatientOrderByRecordDateDesc(patient);
    }
    
    // Получить записи по типу
    public List<MedicalRecord> getRecordsByType(RecordType recordType) {
        return medicalRecordRepository.findByRecordType(recordType);
    }
    
    // Получить записи по врачу
    public List<MedicalRecord> getRecordsByVeterinarian(String veterinarian) {
        return medicalRecordRepository.findByVeterinarian(veterinarian);
    }
    
    // Получить записи за период
    public List<MedicalRecord> getRecordsByDateRange(LocalDate startDate, LocalDate endDate) {
        return medicalRecordRepository.findByRecordDateBetween(startDate, endDate);
    }
}

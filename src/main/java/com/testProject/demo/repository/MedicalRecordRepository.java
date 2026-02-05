package com.testProject.demo.repository;

import com.testProject.demo.model.MedicalRecord;
import com.testProject.demo.model.Patient;
import com.testProject.demo.model.RecordType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {
    List<MedicalRecord> findByPatient(Patient patient);
    List<MedicalRecord> findByVeterinarian(String veterinarian);
    List<MedicalRecord> findByRecordType(RecordType recordType);
    List<MedicalRecord> findByRecordDateBetween(LocalDate startDate, LocalDate endDate);
    List<MedicalRecord> findByPatientOrderByRecordDateDesc(Patient patient);
}

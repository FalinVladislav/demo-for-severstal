package com.testProject.demo.repository;

import com.testProject.demo.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    List<Patient> findByNameContainingIgnoreCase(String name);
    List<Patient> findByOwnerNameContainingIgnoreCase(String ownerName);
    List<Patient> findBySpecies(String species);
}

package com.example.departmentapi;




import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<PatientRequest, Long> {
    // You can add custom queries here if needed
}
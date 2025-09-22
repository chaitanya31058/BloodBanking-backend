package com.example.departmentapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/patient")
@CrossOrigin(origins = "http://localhost:5173") // React frontend access
public class PatientController {

    @Autowired
    private PatientService patientService;

    @PostMapping("/submit")
    public ResponseEntity<String> submitPatientForm(
        @RequestParam("file") MultipartFile file, // Handle file upload
        @RequestParam("firstName") String firstName,
        @RequestParam("lastName") String lastName,
        @RequestParam("dob") String dob,
        @RequestParam("phoneNumber") String phoneNumber,
        @RequestParam("email") String email,
        @RequestParam("sex") String sex,
        @RequestParam("hospitalName") String hospitalName,
        @RequestParam("referredByDoctor") String referredByDoctor,
        @RequestParam("ipNo") String ipNo,
        @RequestParam("bloodGroup") String bloodGroup,
        @RequestParam("wbcCount") String wbcCount,
        @RequestParam("plateletsCount") String plateletsCount,
        @RequestParam("requiredBloodComponents") String requiredBloodComponents,
        @RequestParam("unitsRequired") String unitsRequired,
        @RequestParam("contactName") String contactName,
        @RequestParam("contactPhone") String contactPhone,
        @RequestParam("contactEmail") String contactEmail,
        @RequestParam("contactAddress") String contactAddress,
        @RequestParam("relationWithPatient") String relationWithPatient
    ) {

        try {
            // Ensure the file is not empty
            if (file.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Please provide a file.");
            }

            // Call service to handle file and patient data
            patientService.savePatientWithFile(
                firstName, lastName, dob, phoneNumber, email, sex, hospitalName, referredByDoctor,
                ipNo, bloodGroup, wbcCount, plateletsCount, requiredBloodComponents, unitsRequired,
                contactName, contactPhone, contactEmail, contactAddress, relationWithPatient, file
            );

            return ResponseEntity.status(HttpStatus.OK).body("Patient form submitted successfully!");

        } catch (Exception e) {
            // Log the error for debugging
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong: " + e.getMessage());
        }
    }
}
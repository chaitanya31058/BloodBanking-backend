package com.example.departmentapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    private static final String UPLOAD_DIR = "uploads/"; // Directory to save files

    public void savePatientWithFile(String firstName, String lastName, String dob, String phoneNumber, String email,
                                    String sex, String hospitalName, String referredByDoctor, String ipNo,
                                    String bloodGroup, String wbcCount, String plateletsCount,
                                    String requiredBloodComponents, String unitsRequired, String contactName,
                                    String contactPhone, String contactEmail, String contactAddress,
                                    String relationWithPatient, MultipartFile file) throws IOException {

        // Save the file to disk
        String fileName = file.getOriginalFilename();
        Path path = Paths.get(UPLOAD_DIR + fileName);
        Files.createDirectories(path.getParent()); // Ensure directory exists
        Files.write(path, file.getBytes()); // Write file to disk

        // Create and save the patient entity
        PatientRequest patient = new PatientRequest();
        patient.setFirstName(firstName);
        patient.setLastName(lastName);
        patient.setDob(dob);
        patient.setPhoneNumber(phoneNumber);
        patient.setEmail(email);
        patient.setSex(sex);
        patient.setHospitalName(hospitalName);
        patient.setReferredByDoctor(referredByDoctor);
        patient.setIpNo(ipNo);
        patient.setBloodGroup(bloodGroup);
        patient.setWbcCount(wbcCount);
        patient.setPlateletsCount(plateletsCount);
        patient.setRequiredBloodComponents(requiredBloodComponents);
        patient.setUnitsRequired(unitsRequired);
        patient.setContactName(contactName);
        patient.setContactPhone(contactPhone);
        patient.setContactEmail(contactEmail);
        patient.setContactAddress(contactAddress);
        patient.setRelationWithPatient(relationWithPatient);

        // Save file path or metadata if required
        patient.setFilePath(UPLOAD_DIR + fileName); // File path

        patientRepository.save(patient); // Save patient in database
    }
}
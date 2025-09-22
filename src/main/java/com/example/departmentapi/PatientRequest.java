package com.example.departmentapi;

import jakarta.persistence.*;

@Entity
@Table(name = "patients")
public class PatientRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String dob;
    private String phoneNumber;
    private String email;
    private String sex;
    private String hospitalName;
    private String referredByDoctor;
    private String ipNo;
    private String bloodGroup;
    private String wbcCount;
    private String plateletsCount;
    private String requiredBloodComponents;
    private String unitsRequired;

    private String contactName;
    private String contactPhone;
    private String contactEmail;
    private String contactAddress;
    private String relationWithPatient;

    private String filePath;  // To store file path

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public String getReferredByDoctor() {
        return referredByDoctor;
    }

    public void setReferredByDoctor(String referredByDoctor) {
        this.referredByDoctor = referredByDoctor;
    }

    public String getIpNo() {
        return ipNo;
    }

    public void setIpNo(String ipNo) {
        this.ipNo = ipNo;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getWbcCount() {
        return wbcCount;
    }

    public void setWbcCount(String wbcCount) {
        this.wbcCount = wbcCount;
    }

    public String getPlateletsCount() {
        return plateletsCount;
    }

    public void setPlateletsCount(String plateletsCount) {
        this.plateletsCount = plateletsCount;
    }

    public String getRequiredBloodComponents() {
        return requiredBloodComponents;
    }

    public void setRequiredBloodComponents(String requiredBloodComponents) {
        this.requiredBloodComponents = requiredBloodComponents;
    }

    public String getUnitsRequired() {
        return unitsRequired;
    }

    public void setUnitsRequired(String unitsRequired) {
        this.unitsRequired = unitsRequired;
    }

    public String getContactName() {
        return contactName;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getContactAddress() {
        return contactAddress;
    }

    public void setContactAddress(String contactAddress) {
        this.contactAddress = contactAddress;
    }

    public String getRelationWithPatient() {
        return relationWithPatient;
    }

    public void setRelationWithPatient(String relationWithPatient) {
        this.relationWithPatient = relationWithPatient;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public String toString() {
        return "PatientRequest [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", dob=" + dob
                + ", phoneNumber=" + phoneNumber + ", email=" + email + ", sex=" + sex + ", hospitalName="
                + hospitalName + ", referredByDoctor=" + referredByDoctor + ", ipNo=" + ipNo + ", bloodGroup="
                + bloodGroup + ", wbcCount=" + wbcCount + ", plateletsCount=" + plateletsCount
                + ", requiredBloodComponents=" + requiredBloodComponents + ", unitsRequired=" + unitsRequired
                + ", contactName=" + contactName + ", contactPhone=" + contactPhone + ", contactEmail=" + contactEmail
                + ", contactAddress=" + contactAddress + ", relationWithPatient=" + relationWithPatient + "]";
    }
}
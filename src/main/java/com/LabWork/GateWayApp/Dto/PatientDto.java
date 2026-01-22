package com.LabWork.GateWayApp.Dto;

public class PatientDto {

    private Long id;
    private String name;
    private String gender;
    private Integer age;
    private String contactNumber;

    public PatientDto() {
    }

    public PatientDto(Long id, String name, String gender, Integer age, String contactNumber) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.contactNumber = contactNumber;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }
}


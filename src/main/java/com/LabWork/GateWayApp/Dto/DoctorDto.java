package com.LabWork.GateWayApp.Dto;

public class DoctorDto {

    private Long id;
    private String name;
    private String specialization;
    private Boolean active;

    public DoctorDto() {}

    public DoctorDto(Long id, String name, String specialization, Boolean active) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.active = active;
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

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}

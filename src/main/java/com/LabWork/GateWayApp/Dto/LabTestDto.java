package com.LabWork.GateWayApp.Dto;

public class LabTestDto {

    private Long id;
    private String testName;
    private String status;
    private Double price;

    public LabTestDto() {}

    public LabTestDto(Long id, String testName, String status, Double price) {
        this.id = id;
        this.testName = testName;
        this.status = status;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTestName() {
        return testName;
    }

    public void setTestName(String testName) {
        this.testName = testName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}

package com.LabWork.GateWayApp.Model;

import com.LabWork.GateWayApp.Dto.*;

import java.util.List;

public class DashboardResponse {

    private List<PatientDto> patients;
    private List<DoctorDto> doctors;
    private List<LabTestDto> labTests;

    public DashboardResponse(
            List<PatientDto> patients,
            List<DoctorDto> doctors,
            List<LabTestDto> labTests) {
        this.patients = patients;
        this.doctors = doctors;
        this.labTests = labTests;
    }

    // getters
}

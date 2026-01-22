package com.LabWork.GateWayApp.Service;

import com.LabWork.GateWayApp.Dto.*;
import com.LabWork.GateWayApp.Model.DashboardResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class DashboardBffService {

    private final WebClient webClient;

    public DashboardBffService(WebClient webClient) {
        this.webClient = webClient;
    }

    public DashboardResponse getDashboardData(String token) {

        List<PatientDto> patients =
                webClient.get()
                        .uri("/api/patients")
                        .header("Authorization", token)
                        .retrieve()
                        .bodyToFlux(PatientDto.class)
                        .collectList()
                        .block();

        List<DoctorDto> doctors =
                webClient.get()
                        .uri("/api/doctors")
                        .header("Authorization", token)
                        .retrieve()
                        .bodyToFlux(DoctorDto.class)
                        .collectList()
                        .block();

        List<LabTestDto> labTests =
                webClient.get()
                        .uri("/api/labtests")
                        .header("Authorization", token)
                        .retrieve()
                        .bodyToFlux(LabTestDto.class)
                        .collectList()
                        .block();

        return new DashboardResponse(
                patients,
                doctors,
                labTests
        );
    }
}

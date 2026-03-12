package com.example.agreementservice.dto;

import jakarta.validation.constraints.NotBlank;

public class AgreementUpdateRequestDTO {

    @NotBlank(message = "status is required")
    private String status;

    public AgreementUpdateRequestDTO() {}

    public AgreementUpdateRequestDTO(String status) {
        this.status = status;
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

package com.example.agreementservice.dto;

import jakarta.validation.constraints.NotBlank;

public class AgreementCreateRequestDTO {

    @NotBlank(message = "agreementNumber is required")
    private String agreementNumber;

    @NotBlank(message = "customerId is required")
    private String customerId;

    @NotBlank(message = "status is required")
    private String status;

    public AgreementCreateRequestDTO() {}

    public AgreementCreateRequestDTO(String agreementNumber, String customerId, String status) {
        this.agreementNumber = agreementNumber;
        this.customerId = customerId;
        this.status = status;
    }

    public String getAgreementNumber() { return agreementNumber; }
    public void setAgreementNumber(String agreementNumber) { this.agreementNumber = agreementNumber; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

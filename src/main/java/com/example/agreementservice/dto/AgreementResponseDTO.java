package com.example.agreementservice.dto;

import java.time.LocalDateTime;

public class AgreementResponseDTO {

    private Long id;
    private String agreementNumber;
    private String customerId;
    private String status;
    private LocalDateTime createdAt;

    public AgreementResponseDTO() {}

    public AgreementResponseDTO(Long id, String agreementNumber, String customerId, String status, LocalDateTime createdAt) {
        this.id = id;
        this.agreementNumber = agreementNumber;
        this.customerId = customerId;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAgreementNumber() { return agreementNumber; }
    public void setAgreementNumber(String agreementNumber) { this.agreementNumber = agreementNumber; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}

package com.example.agreementservice.mapper;


import com.example.agreementservice.dto.AgreementCreateRequestDTO;
import com.example.agreementservice.dto.AgreementResponseDTO;
import com.example.agreementservice.dto.AgreementUpdateRequestDTO;
import com.example.agreementservice.entity.Agreement;

public class AgreementMapper {

    // Create DTO → Entity
    public static Agreement toEntity(AgreementCreateRequestDTO dto) {
        Agreement agreement = new Agreement();
        agreement.setAgreementNumber(dto.getAgreementNumber());
        agreement.setCustomerId(dto.getCustomerId());
        agreement.setStatus(dto.getStatus());
        return agreement;
    }

    // Entity → Response DTO
    public static AgreementResponseDTO toResponse(Agreement entity) {
        return new AgreementResponseDTO(
                entity.getId(),
                entity.getAgreementNumber(),
                entity.getCustomerId(),
                entity.getStatus(),
                entity.getCreatedAt()
        );
    }

    // Update DTO → Existing Entity
    public static void updateEntity(AgreementUpdateRequestDTO dto, Agreement entity) {
        entity.setStatus(dto.getStatus());
    }
}

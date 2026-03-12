package com.example.agreementservice.service;


import com.example.agreementservice.dto.AgreementCreateRequestDTO;
import com.example.agreementservice.dto.AgreementResponseDTO;
import com.example.agreementservice.dto.AgreementUpdateRequestDTO;

import java.util.List;

public interface AgreementService {

    AgreementResponseDTO createAgreement(AgreementCreateRequestDTO request);

    AgreementResponseDTO getAgreementById(Long id);

    List<AgreementResponseDTO> getAllAgreements();

    AgreementResponseDTO updateAgreementStatus(Long id, AgreementUpdateRequestDTO request);

    void deleteAgreement(Long id);
}

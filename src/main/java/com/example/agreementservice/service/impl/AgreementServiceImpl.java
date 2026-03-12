package com.example.agreementservice.service.impl;


import com.example.agreementservice.dto.AgreementCreateRequestDTO;
import com.example.agreementservice.dto.AgreementResponseDTO;
import com.example.agreementservice.dto.AgreementUpdateRequestDTO;
import com.example.agreementservice.entity.Agreement;
import com.example.agreementservice.exception.DuplicateResourceException;
import com.example.agreementservice.exception.ResourceNotFoundException;
import com.example.agreementservice.mapper.AgreementMapper;
import com.example.agreementservice.repository.AgreementRepository;
import com.example.agreementservice.service.AgreementService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgreementServiceImpl implements AgreementService {

    private final AgreementRepository agreementRepository;

    public AgreementServiceImpl(AgreementRepository agreementRepository) {
        this.agreementRepository = agreementRepository;
    }

    @Override
    public AgreementResponseDTO createAgreement(AgreementCreateRequestDTO request) {

        // 1) Business Rule: agreementNumber must be unique
        if (agreementRepository.existsByAgreementNumber(request.getAgreementNumber())) {
            throw new DuplicateResourceException("Agreement already exists with agreementNumber: " + request.getAgreementNumber());
        }

        // 2) DTO -> Entity
        Agreement entity = AgreementMapper.toEntity(request);

        // 3) Save in DB
        Agreement saved = agreementRepository.save(entity);

        // 4) Entity -> Response DTO
        return AgreementMapper.toResponse(saved);
    }

    @Override
    public AgreementResponseDTO getAgreementById(Long id) {
        Agreement agreement = agreementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agreement not found with id: " + id));

        return AgreementMapper.toResponse(agreement);
    }

    @Override
    public List<AgreementResponseDTO> getAllAgreements() {
        return agreementRepository.findAll()
                .stream()
                .map(AgreementMapper::toResponse)
                .toList();
    }

    @Override
    public AgreementResponseDTO updateAgreementStatus(Long id, AgreementUpdateRequestDTO request) {

        Agreement existing = agreementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agreement not found with id: " + id));

        // Update only allowed fields (here: status)
        AgreementMapper.updateEntity(request, existing);

        Agreement saved = agreementRepository.save(existing);

        return AgreementMapper.toResponse(saved);
    }

    @Override
    public void deleteAgreement(Long id) {
        Agreement existing = agreementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agreement not found with id: " + id));

        agreementRepository.delete(existing);
    }
}

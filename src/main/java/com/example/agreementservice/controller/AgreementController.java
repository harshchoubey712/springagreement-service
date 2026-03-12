package com.example.agreementservice.controller;


import com.example.agreementservice.dto.AgreementCreateRequestDTO;
import com.example.agreementservice.dto.AgreementResponseDTO;
import com.example.agreementservice.dto.AgreementUpdateRequestDTO;
import com.example.agreementservice.service.AgreementService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agreements")
public class AgreementController {

    private final AgreementService agreementService;

    public AgreementController(AgreementService agreementService) {
        this.agreementService = agreementService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<AgreementResponseDTO> createAgreement(
            @Valid @RequestBody AgreementCreateRequestDTO request
    ) {
        AgreementResponseDTO created = agreementService.createAgreement(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }


    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<AgreementResponseDTO> getAgreementById(@PathVariable Long id) {
        return ResponseEntity.ok(agreementService.getAgreementById(id));
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<AgreementResponseDTO>> getAllAgreements() {
        return ResponseEntity.ok(agreementService.getAllAgreements());
    }

    // UPDATE STATUS
    @PutMapping("/{id}/status")
    public ResponseEntity<AgreementResponseDTO> updateAgreementStatus(
            @PathVariable Long id,
            @Valid @RequestBody AgreementUpdateRequestDTO request
    ) {
        return ResponseEntity.ok(agreementService.updateAgreementStatus(id, request));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAgreement(@PathVariable Long id) {
        agreementService.deleteAgreement(id);
        return ResponseEntity.noContent().build();
    }
}
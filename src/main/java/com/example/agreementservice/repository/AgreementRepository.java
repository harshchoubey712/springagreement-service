package com.example.agreementservice.repository;


import com.example.agreementservice.entity.Agreement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AgreementRepository extends JpaRepository<Agreement, Long> {

    Optional<Agreement> findByAgreementNumber(String agreementNumber);

    boolean existsByAgreementNumber(String agreementNumber);
}

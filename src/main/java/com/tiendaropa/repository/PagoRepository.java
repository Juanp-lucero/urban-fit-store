package com.tiendaropa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tiendaropa.model.Pago;

@Repository
public interface PagoRepository
        extends JpaRepository<Pago, Long> {
}
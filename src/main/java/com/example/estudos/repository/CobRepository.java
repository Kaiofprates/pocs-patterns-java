package com.example.estudos.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.estudos.entity.CobEntity;

public interface CobRepository extends JpaRepository<CobEntity, Long> {
	Optional<CobEntity> findByTxid(String txid);
}

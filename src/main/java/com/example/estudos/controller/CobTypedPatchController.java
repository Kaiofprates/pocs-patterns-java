package com.example.estudos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.estudos.dto.CobPatchRequestDto;
import com.example.estudos.entity.CobEntity;
import com.example.estudos.service.CobService;

@RestController
@RequestMapping("/cobs")
@RequiredArgsConstructor
public class CobTypedPatchController {
	private final CobService cobService;

	@PatchMapping("/{txid}/typed")
	public ResponseEntity<Long> patchTyped(@PathVariable String txid, @RequestBody CobPatchRequestDto patch) {
		CobEntity saved = cobService.patchByTxidTyped(txid, patch);
		return ResponseEntity.ok(saved.getId());
	}
}

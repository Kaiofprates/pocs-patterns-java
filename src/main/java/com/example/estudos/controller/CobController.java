package com.example.estudos.controller;

import java.net.URI;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.fasterxml.jackson.databind.JsonNode;

import com.example.estudos.dto.CobCreateRequestDto;
import com.example.estudos.entity.CobEntity;
import com.example.estudos.service.CobService;

@RestController
@RequestMapping("/cobs")
@RequiredArgsConstructor
public class CobController {
	private final CobService cobService;

	@PostMapping
	public ResponseEntity<Long> create(@RequestBody CobCreateRequestDto request) {
		CobEntity saved = cobService.create(request);

		URI location = ServletUriComponentsBuilder.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(saved.getId())
				.toUri();

		return ResponseEntity.created(location).body(saved.getId());
	}

	@PatchMapping("/{txid}")
	public ResponseEntity<Long> patch(@PathVariable String txid, @RequestBody JsonNode patch) {
		CobEntity saved = cobService.patchByTxid(txid, patch);
		return ResponseEntity.ok(saved.getId());
	}
}

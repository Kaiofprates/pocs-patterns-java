package com.example.estudos.dto;

import java.time.Instant;

public record CobCreateRequestDto(
		CalendarioDto calendario,
		String txid,
		Integer revisao,
		LocDto loc,
		String location,
		String status,
		DevedorDto devedor,
		ValorDto valor,
		String chave,
		String solicitacaoPagador
) {
	public record CalendarioDto(Instant criacao, Integer expiracao) {
	}

	public record LocDto(Long id, String location, String tipoCob) {
	}

	public record DevedorDto(String cpf, String nome) {
	}

	public record ValorDto(String original, Integer modalidadeAlteracao, RetiradaDto retirada) {
	}

	public record RetiradaDto(SaqueDto saque) {
	}

	public record SaqueDto(
			String valor,
			Integer modalidadeAlteracao,
			String modalidadeAgente,
			String prestadorDoServicoDeSaque
	) {
	}
}

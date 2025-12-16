package com.example.estudos.service;

import java.util.Optional;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.fasterxml.jackson.databind.JsonNode;

import com.example.estudos.dto.CobCreateRequestDto;
import com.example.estudos.dto.CobPatchRequestDto;
import com.example.estudos.dto.ValorPatchDto;
import com.example.estudos.entity.CobEntity;
import com.example.estudos.mapper.CobMapper;
import com.example.estudos.dto.patch.UpdateField;
import com.example.estudos.repository.CobRepository;

@Service
@RequiredArgsConstructor
public class CobService {
	private final CobRepository cobRepository;
	private final CobMapper cobMapper;

	@Transactional
	public CobEntity create(CobCreateRequestDto dto) {
		CobEntity entity = cobMapper.toEntity(dto);

		return cobRepository.save(entity);
	}

	@Transactional
	public CobEntity patchByTxidTyped(String txid, CobPatchRequestDto patch) {
		Optional<CobEntity> existingOpt = cobRepository.findByTxid(txid);
		CobEntity entity = existingOpt.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

		UpdateField<String> status = patch.getStatus();
		if (status != null && status.isPresent()) {
			entity.setStatus(status.getValue());
		}

		UpdateField<String> location = patch.getLocation();
		if (location != null && location.isPresent()) {
			entity.setLocation(location.getValue());
		}

		UpdateField<String> solicitacaoPagador = patch.getSolicitacaoPagador();
		if (solicitacaoPagador != null && solicitacaoPagador.isPresent()) {
			entity.setSolicitacaoPagador(solicitacaoPagador.getValue());
		}

		UpdateField<ValorPatchDto> valorField = patch.getValor();
		if (valorField != null && valorField.isPresent()) {
			ValorPatchDto valorPatch = valorField.getValue();
			if (valorPatch == null) {
				entity.setValor(null);
			} else {
				CobEntity.ValorEmbeddable valor = entity.getValor();
				if (valor == null) {
					valor = new CobEntity.ValorEmbeddable();
				}

				UpdateField<String> original = valorPatch.getOriginal();
				if (original != null && original.isPresent()) {
					valor.setOriginal(original.getValue());
				}

				UpdateField<Integer> modalidadeAlteracao = valorPatch.getModalidadeAlteracao();
				if (modalidadeAlteracao != null && modalidadeAlteracao.isPresent()) {
					valor.setModalidadeAlteracao(modalidadeAlteracao.getValue());
				}

				entity.setValor(valor);
			}
		}

		return cobRepository.save(entity);
	}

	@Transactional
	public CobEntity patchByTxid(String txid, JsonNode patch) {
		Optional<CobEntity> existingOpt = cobRepository.findByTxid(txid);
		CobEntity entity = existingOpt.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

		if (patch.has("status")) {
			JsonNode statusNode = patch.get("status");
			entity.setStatus(statusNode.isNull() ? null : statusNode.asText());
		}

		if (patch.has("location")) {
			JsonNode locationNode = patch.get("location");
			entity.setLocation(locationNode.isNull() ? null : locationNode.asText());
		}

		if (patch.has("solicitacaoPagador")) {
			JsonNode solicitacaoNode = patch.get("solicitacaoPagador");
			entity.setSolicitacaoPagador(solicitacaoNode.isNull() ? null : solicitacaoNode.asText());
		}

		if (patch.has("loc")) {
			JsonNode locNode = patch.get("loc");

			boolean deleteLoc = locNode.isNull()
					|| (locNode.isObject() && locNode.has("id") && locNode.get("id").isNull());
			if (deleteLoc) {
				entity.setLoc(null);
			} else if (locNode.isObject()) {
				CobEntity.LocEmbeddable loc = entity.getLoc();
				if (loc == null) {
					loc = new CobEntity.LocEmbeddable();
				}

				if (locNode.has("id")) {
					JsonNode idNode = locNode.get("id");
					loc.setId(idNode.isNull() ? null : idNode.asLong());
				}
				if (locNode.has("location")) {
					JsonNode innerLocation = locNode.get("location");
					loc.setLocation(innerLocation.isNull() ? null : innerLocation.asText());
				}
				if (locNode.has("tipoCob")) {
					JsonNode tipoCobNode = locNode.get("tipoCob");
					loc.setTipoCob(tipoCobNode.isNull() ? null : tipoCobNode.asText());
				}

				entity.setLoc(loc);
			}
		}

		if (patch.has("valor")) {
			JsonNode valorNode = patch.get("valor");
			if (valorNode.isNull()) {
				entity.setValor(null);
			} else if (valorNode.isObject()) {
				CobEntity.ValorEmbeddable valor = entity.getValor();
				if (valor == null) {
					valor = new CobEntity.ValorEmbeddable();
				}

				if (valorNode.has("original")) {
					JsonNode originalNode = valorNode.get("original");
					valor.setOriginal(originalNode.isNull() ? null : originalNode.asText());
				}
				if (valorNode.has("modalidadeAlteracao")) {
					JsonNode modalidadeNode = valorNode.get("modalidadeAlteracao");
					valor.setModalidadeAlteracao(modalidadeNode.isNull() ? null : modalidadeNode.asInt());
				}

				if (valorNode.has("retirada")) {
					JsonNode retiradaNode = valorNode.get("retirada");
					if (retiradaNode.isNull()) {
						valor.setRetirada(null);
					} else if (retiradaNode.isObject()) {
						CobEntity.RetiradaEmbeddable retirada = valor.getRetirada();
						if (retirada == null) {
							retirada = new CobEntity.RetiradaEmbeddable();
						}

						if (retiradaNode.has("saque")) {
							JsonNode saqueNode = retiradaNode.get("saque");
							if (saqueNode.isNull()) {
								retirada.setSaque(null);
							} else if (saqueNode.isObject()) {
								CobEntity.SaqueEmbeddable saque = retirada.getSaque();
								if (saque == null) {
									saque = new CobEntity.SaqueEmbeddable();
								}

								if (saqueNode.has("valor")) {
									JsonNode saqueValorNode = saqueNode.get("valor");
									saque.setValor(saqueValorNode.isNull() ? null : saqueValorNode.asText());
								}
								if (saqueNode.has("modalidadeAlteracao")) {
									JsonNode saqueModalidadeNode = saqueNode.get("modalidadeAlteracao");
									saque.setModalidadeAlteracao(saqueModalidadeNode.isNull() ? null : saqueModalidadeNode.asInt());
								}
								if (saqueNode.has("modalidadeAgente")) {
									JsonNode modalidadeAgenteNode = saqueNode.get("modalidadeAgente");
									saque.setModalidadeAgente(modalidadeAgenteNode.isNull() ? null : modalidadeAgenteNode.asText());
								}
								if (saqueNode.has("prestadorDoServicoDeSaque")) {
									JsonNode prestadorNode = saqueNode.get("prestadorDoServicoDeSaque");
									saque.setPrestadorDoServicoDeSaque(prestadorNode.isNull() ? null : prestadorNode.asText());
								}

								retirada.setSaque(saque);
							}
						}

						valor.setRetirada(retirada);
					}
				}

				entity.setValor(valor);
			}
		}

		return cobRepository.save(entity);
	}
}

package com.example.estudos.dto;

import com.example.estudos.dto.patch.UpdateField;

public class CobPatchRequestDto {
	private UpdateField<String> status = UpdateField.absent();
	private UpdateField<String> location = UpdateField.absent();
	private UpdateField<String> solicitacaoPagador = UpdateField.absent();
	private UpdateField<ValorPatchDto> valor = UpdateField.absent();

	public UpdateField<String> getStatus() {
		return status;
	}

	public void setStatus(UpdateField<String> status) {
		this.status = status == null ? UpdateField.absent() : status;
	}

	public UpdateField<String> getLocation() {
		return location;
	}

	public void setLocation(UpdateField<String> location) {
		this.location = location == null ? UpdateField.absent() : location;
	}

	public UpdateField<String> getSolicitacaoPagador() {
		return solicitacaoPagador;
	}

	public void setSolicitacaoPagador(UpdateField<String> solicitacaoPagador) {
		this.solicitacaoPagador = solicitacaoPagador == null ? UpdateField.absent() : solicitacaoPagador;
	}

	public UpdateField<ValorPatchDto> getValor() {
		return valor;
	}

	public void setValor(UpdateField<ValorPatchDto> valor) {
		this.valor = valor == null ? UpdateField.absent() : valor;
	}
}

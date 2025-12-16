package com.example.estudos.dto;

import com.example.estudos.dto.patch.UpdateField;

public class ValorPatchDto {
	private UpdateField<String> original = UpdateField.absent();
	private UpdateField<Integer> modalidadeAlteracao = UpdateField.absent();

	public UpdateField<String> getOriginal() {
		return original;
	}

	public void setOriginal(UpdateField<String> original) {
		this.original = original == null ? UpdateField.absent() : original;
	}

	public UpdateField<Integer> getModalidadeAlteracao() {
		return modalidadeAlteracao;
	}

	public void setModalidadeAlteracao(UpdateField<Integer> modalidadeAlteracao) {
		this.modalidadeAlteracao = modalidadeAlteracao == null ? UpdateField.absent() : modalidadeAlteracao;
	}
}

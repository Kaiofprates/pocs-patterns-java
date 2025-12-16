package com.example.estudos.entity;

import java.time.Instant;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "cob")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CobEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Embedded
	private CalendarioEmbeddable calendario;

	@Column(nullable = false, unique = true)
	private String txid;

	private Integer revisao;

	@Embedded
	@AttributeOverrides({
			@AttributeOverride(name = "id", column = @Column(name = "loc_id")),
			@AttributeOverride(name = "location", column = @Column(name = "loc_location")),
			@AttributeOverride(name = "tipoCob", column = @Column(name = "loc_tipo_cob"))
	})
	private LocEmbeddable loc;

	@Column(name = "location")
	private String location;

	private String status;

	@Embedded
	@AttributeOverrides({
			@AttributeOverride(name = "cpf", column = @Column(name = "devedor_cpf")),
			@AttributeOverride(name = "nome", column = @Column(name = "devedor_nome"))
	})
	private DevedorEmbeddable devedor;

	@Embedded
	@AttributeOverrides({
			@AttributeOverride(name = "original", column = @Column(name = "valor_original")),
			@AttributeOverride(name = "modalidadeAlteracao", column = @Column(name = "valor_modalidade_alteracao")),
			@AttributeOverride(name = "retirada.saque.valor", column = @Column(name = "valor_retirada_saque_valor")),
			@AttributeOverride(name = "retirada.saque.modalidadeAlteracao", column = @Column(name = "valor_retirada_saque_modalidade_alteracao")),
			@AttributeOverride(name = "retirada.saque.modalidadeAgente", column = @Column(name = "valor_retirada_saque_modalidade_agente")),
			@AttributeOverride(name = "retirada.saque.prestadorDoServicoDeSaque", column = @Column(name = "valor_retirada_saque_prestador"))
	})
	private ValorEmbeddable valor;

	private String chave;

	@Column(length = 2048)
	private String solicitacaoPagador;

	@Embeddable
	@Getter
	@Setter
	@NoArgsConstructor
	@AllArgsConstructor
	public static class CalendarioEmbeddable {
		private Instant criacao;
		private Integer expiracao;
	}

	@Embeddable
	@Getter
	@Setter
	@NoArgsConstructor
	@AllArgsConstructor
	public static class LocEmbeddable {
		private Long id;
		private String location;
		private String tipoCob;
	}

	@Embeddable
	@Getter
	@Setter
	@NoArgsConstructor
	@AllArgsConstructor
	public static class DevedorEmbeddable {
		private String cpf;
		private String nome;
	}

	@Embeddable
	@Getter
	@Setter
	@NoArgsConstructor
	@AllArgsConstructor
	public static class ValorEmbeddable {
		private String original;
		private Integer modalidadeAlteracao;

		@Embedded
		private RetiradaEmbeddable retirada;
	}

	@Embeddable
	@Getter
	@Setter
	@NoArgsConstructor
	@AllArgsConstructor
	public static class RetiradaEmbeddable {
		@Embedded
		private SaqueEmbeddable saque;
	}

	@Embeddable
	@Getter
	@Setter
	@NoArgsConstructor
	@AllArgsConstructor
	public static class SaqueEmbeddable {
		private String valor;
		private Integer modalidadeAlteracao;
		private String modalidadeAgente;
		private String prestadorDoServicoDeSaque;
	}
}

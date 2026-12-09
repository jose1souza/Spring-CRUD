package br.edu.ifsuldeminas.mch.web3.springcrud.model;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "receitas_oftalmologicas")
public class ReceitaOftalmologica {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;

	@NotNull(message = "O grau esquerdo é obrigatório")
	private Double grauEsquerdo;

	@NotNull(message = "O grau direito é obrigatório")
	private Double grauDireito;

	@NotNull(message = "A data de emissão é obrigatória")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate dataEmissao;

	@NotBlank(message = "A observação é obrigatória")
	private String observacao;

	@OneToOne(mappedBy = "receita")
	private Oculos oculos;

	public ReceitaOftalmologica() {
	}

	public ReceitaOftalmologica(Integer id) {
		this.id = id;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Double getGrauEsquerdo() {
		return grauEsquerdo;
	}

	public void setGrauEsquerdo(Double grauEsquerdo) {
		this.grauEsquerdo = grauEsquerdo;
	}

	public Double getGrauDireito() {
		return grauDireito;
	}

	public void setGrauDireito(Double grauDireito) {
		this.grauDireito = grauDireito;
	}

	public LocalDate getDataEmissao() {
		return dataEmissao;
	}

	public void setDataEmissao(LocalDate dataEmissao) {
		this.dataEmissao = dataEmissao;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public Oculos getOculos() {
		return oculos;
	}

	public void setOculos(Oculos oculos) {
		this.oculos = oculos;
	}
}

package br.edu.ifsuldeminas.mch.web3.springcrud.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "oculos")
public class Oculos {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;

	@NotBlank(message = "A marca é obrigatória")
	private String marca;

	@NotBlank(message = "O modelo é obrigatório")
	private String modelo;

	@NotBlank(message = "A cor é obrigatória")
	private String cor;

	@NotNull(message = "O preço é obrigatório")
	@DecimalMin(value = "0.01", message = "O preço deve ser maior que zero")
	private Double preco;

	@OneToOne
	@JoinColumn(name = "receita_id")
	private ReceitaOftalmologica receita;

	public Oculos() {
	}

	public Oculos(Integer id) {
		this.id = id;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public Double getPreco() {
		return preco;
	}

	public void setPreco(Double preco) {
		this.preco = preco;
	}

	public ReceitaOftalmologica getReceita() {
		return receita;
	}

	public void setReceita(ReceitaOftalmologica receita) {
		this.receita = receita;
	}
}

package com.example.demorest.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;
import java.util.Objects;

@Entity // Indica que esta classe é uma Entidade JPA
public class Tarefa {

	@Id // Define o campo como a chave primária
	@GeneratedValue(strategy = GenerationType.IDENTITY) // Configura o auto-incremento
	private Long id;

	private String nome;
	private LocalDate dataEntrega; // Usamos LocalDate para representar apenas a data
	private String responsavel;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public LocalDate getDataEntrega() {
		return dataEntrega;
	}

	public void setDataEntrega(LocalDate dataEntrega) {
		this.dataEntrega = dataEntrega;
	}

	public String getResponsavel() {
		return responsavel;
	}

	public void setResponsavel(String responsavel) {
		this.responsavel = responsavel;
	}

	@Override
	public int hashCode() {
		return Objects.hash(dataEntrega, id, nome, responsavel);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Tarefa other = (Tarefa) obj;
		return Objects.equals(dataEntrega, other.dataEntrega) && Objects.equals(id, other.id)
				&& Objects.equals(nome, other.nome) && Objects.equals(responsavel, other.responsavel);
	}

	@Override
	public String toString() {
		return "Tarefa [id=" + id + ", nome=" + nome + ", dataEntrega=" + dataEntrega + ", responsavel=" + responsavel
				+ "]";
	}

	public Tarefa(Long id, String nome, LocalDate dataEntrega, String responsavel) {
		super();
		this.id = id;
		this.nome = nome;
		this.dataEntrega = dataEntrega;
		this.responsavel = responsavel;
	}

	public Tarefa() {

	}

}
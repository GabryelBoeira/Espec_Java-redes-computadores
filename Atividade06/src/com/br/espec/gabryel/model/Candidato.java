package com.br.espec.gabryel.model;

import java.io.Serializable;
import java.util.StringJoiner;

public class Candidato implements Serializable {

	private static final long serialVersionUID = -6296547384864228595L;
	
	private String nome;
	private Integer numCantidado;
	
	public Candidato() {}

	public Candidato(String nome, Integer numCantidado) {
		super();
		this.nome = nome;
		this.numCantidado = numCantidado;
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public Integer getNumCantidado() {
		return numCantidado;
	}
	
	public void setNumCantidado(Integer numCantidado) {
		this.numCantidado = numCantidado;
	}

	@Override
	public String toString() {
		return new StringJoiner(", ", Candidato.class.getSimpleName() + "[", "]")
				.add("nome=' " + nome + "'")
				.add("numCantidado= " + numCantidado)
				.toString();
	}
}

package com.br.espec.gabryel.model;

import java.io.Serializable;

public class Candidato implements Serializable {

	/**
	 * @author gabryel
	 * @since 12/12/2021 
	 */
	private static final long serialVersionUID = -6296547384864228595L;
	
	private String nome;
	private Integer numCantidado;
	
	Candidato() {
		
	}
	
	Candidato(String nome, Integer numCantidado) {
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
}

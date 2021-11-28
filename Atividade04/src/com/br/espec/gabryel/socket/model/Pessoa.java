package com.br.espec.gabryel.socket.model;

import java.io.Serializable;

public class Pessoa implements Serializable {

	/**
	 * @author gabryel
	 * @since 28/11/2021
	 */
	private static final long serialVersionUID = 3557558868685598244L;

	private String nome;
	private Integer idade;

	public Pessoa() {
	}

	public Pessoa(String nome, Integer idade) {
		super();
		this.nome = nome;
		this.idade = idade;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	
	public Integer getIdade() {
		return idade;
	}

	public void setIdade(Integer idade) {
		this.idade = idade;
	}
	
	@Override
	public String toString() {
		return "Pessoa [" + (nome != null ? "nome=" + nome + ", " : "") + (idade != null ? "idade=" + idade : "") + "]";
	}
}

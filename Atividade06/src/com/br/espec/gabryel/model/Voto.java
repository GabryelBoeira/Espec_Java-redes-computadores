package com.br.espec.gabryel.model;

import java.io.Serializable;

public class Voto implements Serializable {

	/**
	 * @author gabryel
	 * @since 12/12/2021
	 * 
	 */
	private static final long serialVersionUID = 7246144215906585608L;

	private Integer totalVotos;
	private Candidato candidato;

	Voto() {}

	Voto(Integer totalVotos, Candidato candidato) {
		super();
		this.totalVotos = totalVotos;
		this.candidato = candidato;
	}

	public Integer getTotalVotos() {
		return totalVotos;
	}

	public void setTotalVotos(Integer totalVotos) {
		this.totalVotos = totalVotos;
	}

	public Candidato getCandidato() {
		return candidato;
	}

	public void setCandidato(Candidato candidato) {
		this.candidato = candidato;
	}
}

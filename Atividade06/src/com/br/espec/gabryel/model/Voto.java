package com.br.espec.gabryel.model;

import java.io.Serializable;

public class Voto implements Serializable {

	private static final long serialVersionUID = 7246144215906585608L;

	private Integer totalVotos;
	private Candidato candidato;

	public Voto() {}

	public Voto(Integer totalVotos, Candidato candidato) {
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

	@Override
	public String toString() {
		final StringBuilder sb = new StringBuilder("Voto{");
		sb.append(" totalVotos= ").append(totalVotos);
		sb.append(" candidato= ").append(candidato.toString());
		sb.append('}');
		return sb.toString();
	}
}

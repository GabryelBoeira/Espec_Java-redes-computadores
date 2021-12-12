package com.br.espec.gabryel.servidor.service;

import java.util.List;

import com.br.espec.gabryel.model.Voto;

public interface ContarVotosService {

	Integer adicionarVotos(List<Voto> votoList);
}

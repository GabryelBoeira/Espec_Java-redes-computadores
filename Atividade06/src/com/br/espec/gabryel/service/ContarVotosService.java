package com.br.espec.gabryel.service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

import com.br.espec.gabryel.model.Voto;

public interface ContarVotosService extends Remote{

	void adicionarVotos(List<Voto> votoList) throws RemoteException;

}

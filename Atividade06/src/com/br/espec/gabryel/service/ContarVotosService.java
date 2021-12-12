package com.br.espec.gabryel.service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

import com.br.espec.gabryel.model.Voto;

public interface ContarVotosService extends Remote{

	Integer adicionarVotos(List<Voto> votoList) throws RemoteException;
	
	Integer atualizarVotos(List<Voto> votoList) throws RemoteException;
	
	void exibirParciais() throws RemoteException;
}

package br.com.espec;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface InterfaceValidador extends Remote {
	
	boolean validaCpf(String cpf) throws RemoteException;
	
	String maiorMenorZero(int valor) throws RemoteException;

}

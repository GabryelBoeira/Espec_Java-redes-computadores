package br.com.espec.servidor;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

import br.com.espec.InterfaceValidador;

public class ServidorRMI2 implements InterfaceValidador {

	ServidorRMI2() {
	}

	public static void main(String[] args) {
		
		try {
			InterfaceValidador skeleton = (InterfaceValidador) UnicastRemoteObject.exportObject(new ServidorRMI2(), 1099);
		} catch (RemoteException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public boolean validaCpf(String cpf) throws RemoteException {
		return cpf.length() == 11;
	}

	@Override
	public String maiorMenorZero(int valor) throws RemoteException {
	
		if(valor > 0) return "maior que zero!";
		
		if(valor == 0) return "igual a zero";
		
		return "menor que zero!";		
	}
}

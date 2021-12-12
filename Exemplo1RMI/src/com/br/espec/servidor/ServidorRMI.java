package com.br.espec.servidor;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

import com.br.espec.OlaMundoInterface;

public class ServidorRMI implements OlaMundoInterface {
	
	public static void main(String[] args) {
		System.out.println("Servidor Iniciou");
		try {
			//Registrando o RMI
			Registry servidorRegistry = LocateRegistry.createRegistry(1099);
			
			//Criacao do Skeleton informando o servidor de Remote 
			OlaMundoInterface skeleton = (OlaMundoInterface) UnicastRemoteObject.exportObject(new ServidorRMI(), 0);
			
			//Utilizando o rebind para nao sobrescrever uma conumicacao em anterior criando assim uma nova  
			servidorRegistry.rebind("olaMundo", skeleton);
			
			System.out.println("Servidor aguardando conexao....");
		} catch (RemoteException e) {
			
			e.printStackTrace();
		}
	}

	@Override
	public String olaMundo() throws RemoteException {		
		return "Ola mundo do RMI";
	}
}

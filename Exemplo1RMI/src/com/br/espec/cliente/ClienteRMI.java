package com.br.espec.cliente;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

import com.br.espec.OlaMundoInterface;

public class ClienteRMI {

	public static void main(String[] args) {

		try {
			// Buscar servidor criado
			Registry servidorRegistry = LocateRegistry.getRegistry("127.0.0.1", 1099);

			// stub e o retorno da busca da interface no servidor
			OlaMundoInterface stub = (OlaMundoInterface) servidorRegistry.lookup("olaMundo");
			
			//Utilizando metodo OlaMundo sem a implementacao no cliente
			System.out.println("Solicitar ao servidor: " + stub.olaMundo());

		} catch (RemoteException e) {

			e.printStackTrace();
		} catch (NotBoundException e) {
			System.out.println("Nao encontrou a interface do pelo nome no servidor");
			e.printStackTrace();
		}
	}

}

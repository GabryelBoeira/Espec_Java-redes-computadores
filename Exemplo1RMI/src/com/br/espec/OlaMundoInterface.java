package com.br.espec;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface OlaMundoInterface extends Remote {

	public String olaMundo() throws RemoteException;
}

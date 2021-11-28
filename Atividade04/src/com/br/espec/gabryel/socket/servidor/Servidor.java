package com.br.espec.gabryel.socket.servidor;

import java.io.DataOutputStream;
import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;

import com.br.espec.gabryel.socket.model.Pessoa;

public class Servidor extends Thread {

	private Socket socket;

	Servidor(Socket conexao) {

		this.socket = conexao;
	}

	@Override
	public void run() {
		try {

			ObjectInputStream entradaObjetos = new ObjectInputStream(socket.getInputStream());
			DataOutputStream saida = new DataOutputStream(socket.getOutputStream());
			Pessoa pessoa = (Pessoa) entradaObjetos.readObject();

			Boolean retorno = null;

			if (pessoa == null) {

				retorno = Boolean.FALSE;
			} else if (pessoa.getNome() == null) {

				retorno = Boolean.FALSE;
			} else if (pessoa.getIdade() == null) {

				retorno = Boolean.FALSE;
			} else {
				retorno = Boolean.TRUE;
			}
			
			System.out.println(pessoa.toString());			
			saida.writeBoolean(retorno);

			socket.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {

		System.out.println("Servidor Iniciou");
		try {

			ServerSocket serverSocket = new ServerSocket(50000);

			while (true) {

				Socket socketCliente = serverSocket.accept();
				Servidor servidorThread = new Servidor(socketCliente);
				servidorThread.start();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}

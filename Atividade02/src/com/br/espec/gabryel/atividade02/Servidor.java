package com.br.espec.gabryel.atividade02;

import java.io.DataInputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor extends Thread {

	private Socket socket;

	Servidor(Socket conexao) {

		this.socket = conexao;
	}

	@Override
	public void run() {
		try {
	
			DataInputStream entrada = new DataInputStream(socket.getInputStream());
			
			String mensagem = entrada.readUTF();
			System.out.println("Mensagem do cliente: " + mensagem);
			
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

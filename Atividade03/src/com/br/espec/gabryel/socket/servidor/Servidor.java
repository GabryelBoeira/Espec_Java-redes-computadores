package com.br.espec.gabryel.socket.servidor;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;

import com.br.espec.gabryel.socket.model.Pessoa;

public class Servidor {

	private static Socket socket;
	private static ServerSocket serverSocket;

	private static ObjectInputStream entradaObjetos;
	//private static DataOutputStream saida;

	public static void main(String[] args) {

		System.out.println("Servidor Iniciou");

		try {

			// Criação Porta de recepção
			serverSocket = new ServerSocket(50000);
			socket = serverSocket.accept();// cria o canal de comunicação para a entrada de dados

			entradaObjetos = new ObjectInputStream(socket.getInputStream());
			Pessoa p = (Pessoa) entradaObjetos.readObject();
			
			System.out.println(p.toString());
			
			socket.close();
			
		} catch (Exception e) {

			e.printStackTrace();
		}
	}


}

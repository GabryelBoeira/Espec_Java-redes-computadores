package com.br.espec.gabryel.socket.cliente;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

import com.br.espec.gabryel.socket.model.Pessoa;

public class Cliente {
	
	private static Socket socket;
	
	private static ObjectOutputStream saida;
	private static DataOutputStream entrada;
	
	public static void main(String[] args) {
		
		try {
			socket = new Socket("127.0.0.1", 50000);
			saida = new ObjectOutputStream(socket.getOutputStream());
			
			Pessoa pessoa = new Pessoa("jose", 15);
			
			saida.writeObject(pessoa);
			
			socket.close();
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	
	}
}

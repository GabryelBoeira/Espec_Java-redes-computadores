package com.br.espec.gabryel.atividade02;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.Socket;

public class Cliente {

	private static Socket socket;	
	private static DataOutputStream saida;
	private static boolean continuar = true;
	
	public static void main(String[] args) {
		
		try {
			socket = new Socket("127.0.0.1", 50000); 
			saida = new DataOutputStream(socket.getOutputStream());
			
			do {
				
				BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
				System.out.println("Informe uma mensagem para enviar ao servidor");
				System.out.println("ou para encerrar digite SAIR");
				
				String mensagem = br.readLine();
				
				if (mensagem.equalsIgnoreCase("sair")) {
					
					continuar = false;
				} else {
					
					saida.writeUTF(mensagem);
				}
				
			} while (continuar);
			
			socket.close();
			System.out.println("Sistema finalizado");
		} catch (Exception e) {
			
			e.printStackTrace();
		}	
	}
}

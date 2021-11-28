package com.br.espec.gabryel.atividade02;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.Socket;

public class Cliente {

	private static Socket socket;
	
	private static DataInputStream entrada;
	private static DataOutputStream saida;
	
	public static void main(String[] args) {
		
		try {
			
			//Inicialização da comunicação e informações
			socket = new Socket("localhost", 50000); 
			
			entrada = new DataInputStream(socket.getInputStream());
			saida = new DataOutputStream(socket.getOutputStream());
			
			// recebe do usuario algum valor
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			System.out.println("Informe um CPF para consultar: ");
			String cpfInformado = br.readLine();				
			
			//Enviar valor para o servidor 
			saida.writeUTF(cpfInformado);
			
			//Receber resultado do servidor 
			Boolean isResultado = entrada.readBoolean();
			
			//Mostrar o resultado
			
			if(isResultado) {
				
				System.out.println("O CPF : " + cpfInformado + " informado é valido ");
			} else {
				
				System.out.println("O CPF : " + cpfInformado + " informado é invalido ");
			}
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	
	}
}

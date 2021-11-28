package com.br.espec.gabryel.atividade02;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {

	private static Socket socket;
	private static ServerSocket serverSocket;

	private static DataInputStream entrada;
	private static DataOutputStream saida;

	public static void main(String[] args) {

		System.out.println("Servidor Iniciou");

		try {

			// Criação Porta de recepção
			serverSocket = new ServerSocket(50000);
			socket = serverSocket.accept();// cria o canal de comunicação para a entrada de dados

			// Criar os fluxos de entrada e saída
			entrada = new DataInputStream(socket.getInputStream());
			saida = new DataOutputStream(socket.getOutputStream());

			// Recebimento do valor inteiro
			String cpfInformado = entrada.readUTF();

			// Processamento do valor
			boolean resultado;
			resultado = validaCpfInformado(cpfInformado);

			// Envio dos dados
			saida.writeBoolean(resultado);

			socket.close();

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	public static boolean validaCpfInformado(String cpfInformado) {

		try {

			String cpfLimpo = cpfInformado.replaceAll("[^\\d]", "");

			if (cpfLimpo.length() != 11 || cpfLimpo.equals(String.format("%" + 11 + "s", "").replaceAll(" ", String.valueOf(cpfLimpo.charAt(0))))) return false;

			String cpfSemDigitos = cpfLimpo.substring(0, 9);
			String digito1 = calcularDigitoCpf(cpfSemDigitos);
			String digito2 = calcularDigitoCpf(cpfSemDigitos + digito1);
			String cpfValidado = cpfSemDigitos + digito1 + digito2;
		
			if(cpfLimpo.equals(cpfValidado)) return true;
			
			return false;
			
		} catch (Exception e) {

			return false;
		}
	}

	public static String calcularDigitoCpf(String cpfProcessado) {

		int digGerado = 0, resultado;
		int mult = cpfProcessado.length() + 1;
		char[] charCpf = cpfProcessado.toCharArray();

		for (int i = 0; i < cpfProcessado.length(); i++) {

			digGerado += (charCpf[i] - 48) * mult--;
		}

		resultado = 11 - (digGerado % 11);
		return resultado <= 9 ? String.valueOf(resultado) : "0";
	}

}

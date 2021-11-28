package com.br.espec.gabryel.socket.cliente;

import java.io.DataInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import javax.swing.JOptionPane;
import com.br.espec.gabryel.socket.model.Pessoa;
import com.br.espec.gabryel.socket.view.TelaInicial;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Cliente3 implements ActionListener {

	private static Socket socket;
	private static ObjectOutputStream saida;
	private static DataInputStream entrada;
	static Cliente3 principal = new Cliente3();
	private static TelaInicial tela = new TelaInicial(principal);

	public static void main(String[] args) {
		tela.setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent act) {
		try {
			if (act.getSource().hashCode() == TelaInicial.getBtnNewButton().hashCode()) {
				Pessoa pessoa = new Pessoa(TelaInicial.getFieldNome().getText(),
						Integer.parseInt(TelaInicial.getFieldIdade().getText()));
				enviarPessoaServidor(pessoa);
			} else {
				JOptionPane.showMessageDialog(null, "Acao nao encontrada", "Erro", JOptionPane.ERROR_MESSAGE);
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Acao realizada invalida, verifique e tente novamente", "Erro",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	public void enviarPessoaServidor(final Pessoa pessoa) {
		String resultado = "Falha na tentativa de acessar o servidor";
		try {
			socket = new Socket("localhost", 50000);
			entrada = new DataInputStream(socket.getInputStream());
			saida = new ObjectOutputStream(socket.getOutputStream());
			saida.writeObject(pessoa);
			Boolean retorno = entrada.readBoolean();

			if (retorno == null || retorno == false) {
				TelaInicial.getTextPaneResultado().setText(resultado);
			} else {
				TelaInicial.getTextPaneResultado().setText("Recebeu do servidro: Dados recebidos corretamente!");
			}
			socket.close();
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, resultado.toString(), "Erro", JOptionPane.ERROR_MESSAGE);
		}
	}
}

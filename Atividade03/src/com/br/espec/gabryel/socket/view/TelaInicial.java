package com.br.espec.gabryel.socket.view;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import javax.swing.border.EmptyBorder;

import java.awt.event.ActionListener;

public class TelaInicial extends JFrame {

	private static final long serialVersionUID = 1L;
	private static JPanel contentPane;
	private static JTextField fieldNome;
	private static JTextField fieldIdade;
	private static JButton btnNewButton = new JButton("Enviar");
	private static JTextPane textPaneResultado = new JTextPane();

	public TelaInicial(ActionListener action) {

		setTitle("Atividade 03");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 547, 423);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lbNome = new JLabel("Nome");
		lbNome.setBounds(10, 10, 55, 16);
		contentPane.add(lbNome);

		fieldNome = new JTextField();
		fieldNome.setBounds(10, 30, 500, 20);
		contentPane.add(fieldNome);
		fieldNome.setColumns(1);

		JLabel lbIdade = new JLabel("Idade");
		lbIdade.setBounds(10, 62, 55, 16);
		contentPane.add(lbIdade);

		fieldIdade = new JTextField();
		fieldIdade.setBounds(10, 80, 500, 20);
		contentPane.add(fieldIdade);
		fieldIdade.setColumns(1);

		JLabel lblNewLabel = new JLabel("Retorno do Servidor");
		lblNewLabel.setBounds(12, 172, 199, 20);
		contentPane.add(lblNewLabel);

		textPaneResultado.setBounds(10, 191, 509, 181);
		contentPane.add(textPaneResultado);

		btnNewButton.setBounds(406, 112, 104, 26);
		btnNewButton.addActionListener(action);
		btnNewButton.setMnemonic('N');
		contentPane.add(btnNewButton);
	}

	public static JTextField getFieldNome() {
		return fieldNome;
	}

	public static JTextField getFieldIdade() {
		return fieldIdade;
	}

	public static JButton getBtnNewButton() {
		return btnNewButton;
	}

	public static JTextPane getTextPaneResultado() {
		return textPaneResultado;
	}
}

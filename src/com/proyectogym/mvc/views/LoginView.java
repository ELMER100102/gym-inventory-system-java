package com.proyectogym.mvc.views;

import java.awt.Font;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class LoginView extends JFrame {

	private JPanel contentPane;
	private JTextField txtUser;
	private JPasswordField txtPass;
	private JButton btnJoin;

	public LoginView() {
		setTitle("Iniciar Sesión - Gym Manager");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setResizable(false);
		setBounds(100, 100, 350, 400);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblTitle = new JLabel("¡BIENVENIDO!");
		lblTitle.setFont(new Font("Tahoma", Font.BOLD, 22));
		lblTitle.setForeground(new Color(255, 215, 0));
		lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitle.setBounds(10, 30, 314, 30);
		contentPane.add(lblTitle);

		JLabel lblUser = new JLabel("Usuario:");
		lblUser.setForeground(new Color(255, 215, 0));
		lblUser.setBounds(40, 100, 250, 20);
		contentPane.add(lblUser);

		txtUser = new JTextField();
		txtUser.setForeground(new Color(255, 215, 0));
		txtUser.setBounds(40, 125, 250, 35);
		contentPane.add(txtUser);

		JLabel lblPass = new JLabel("Contraseña:");
		lblPass.setForeground(new Color(255, 215, 0));
		lblPass.setBounds(40, 180, 250, 20);
		contentPane.add(lblPass);

		txtPass = new JPasswordField();
		txtPass.setForeground(new Color(255, 215, 0));
		txtPass.setBounds(40, 205, 250, 35);
		contentPane.add(txtPass);

		btnJoin = new JButton("Ingresar");
		btnJoin.setForeground(new Color(255, 215, 0));
		btnJoin.setBounds(40, 280, 250, 40);
		contentPane.add(btnJoin);

		setLocationRelativeTo(null);
	}

	public JTextField getTxtUser() {return txtUser;}
	public JPasswordField getTxtPass() {return txtPass;}
	public JButton getBtnJoin() {return btnJoin;}
}
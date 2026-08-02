package com.proyectogym.mvc.views.clients;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class EmergencyContact extends JPanel {
	private JButton btnSave;
	private JTextField txtName;
	private JTextField txtPhone;
	private JButton btnReturn;

	/**
	 * Create the panel.
	 */
	public EmergencyContact() {
		setLayout(null);
		
		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setForeground(new Color(255, 215, 0));
		lblNombre.setBounds(30, 25, 46, 14);
		add(lblNombre);
		
		JLabel lblTelefono = new JLabel("Telefono");
		lblTelefono.setForeground(new Color(255, 215, 0));
		lblTelefono.setBounds(30, 83, 46, 14);
		add(lblTelefono);
		
		btnSave = new JButton("Guardar");
		btnSave.setForeground(new Color(255, 215, 0));
		btnSave.setBounds(25, 157, 89, 23);
		add(btnSave);
		
		btnReturn =new JButton("Regresar");
		btnReturn.setForeground(new Color(255, 215, 0));
	
		btnReturn.setBounds(124, 157, 89, 23);
		add(btnReturn);
		
		txtName = new JTextField();
		txtName.setForeground(new Color(255, 215, 0));
		txtName.setBounds(25, 50, 188, 25);
		add(txtName);
		txtName.setColumns(10);
		
		txtPhone = new JTextField();
		txtPhone.setForeground(new Color(255, 215, 0));
		txtPhone.setBounds(25, 104, 188, 25);
		add(txtPhone);
		txtPhone.setColumns(10);

	}
	public JTextField getTxtName() {return txtName;}
	public JTextField getTxtPhone() {return txtPhone;}
	public JButton getBtnSave() {return btnSave;}
	public JButton getBtnReturn() {return btnReturn;}
}

package com.proyectogym.mvc.views.equipment;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JLabel;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JDateChooser;

import javax.swing.JComboBox;
import javax.swing.JSpinner;
import java.awt.ComponentOrientation;
import javax.swing.SwingConstants;
import java.awt.FlowLayout;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import javax.swing.ImageIcon;
import java.awt.Color;

public class Form extends JPanel {
	private JTextField txtMachineName;
	private JLabel lblNumber;
	private JTextField txtBrand;
	private JLabel lblPhoto;
	private JButton btnAddPhoto;
	private JButton btnSave;
	private JButton btnDelete;
	private JButton btnNew;
	private JComboBox comboBox;

	/**
	 * Create the panel.
	 */
	public Form() {
		
		JPanel panel = new JPanel();
		panel.setBounds(0, 0, 335, 542);
		TitledBorder border = BorderFactory.createTitledBorder("Datos de la Maquina");
		border.setTitleColor(new Color(255, 215, 0));
		setLayout(null);
		panel.setBorder(border);
		panel.setPreferredSize(new Dimension(200, 10));
		add(panel);
		panel.setLayout(null);
		
		JLabel lblName = new JLabel("Nombre de la Maquina");
		lblName.setForeground(new Color(255, 215, 0));
		lblName.setBounds(118, 276, 157, 23);
		panel.add(lblName);
		
		txtMachineName = new JTextField();
		txtMachineName.setForeground(new Color(255, 215, 0));
		txtMachineName.setBounds(60, 310, 215, 25);
		panel.add(txtMachineName);
		txtMachineName.setColumns(10);
		
		JLabel lblBrand = new JLabel("Marca");
		lblBrand.setForeground(new Color(255, 215, 0));
		lblBrand.setBounds(159, 341, 72, 23);
		panel.add(lblBrand);
		
		JLabel lblCondition = new JLabel("Condicion");
		lblCondition.setForeground(new Color(255, 215, 0));
		lblCondition.setBounds(148, 403, 83, 14);
		panel.add(lblCondition);
		
		lblNumber = new JLabel("M\u00E1quina #");
		lblNumber.setForeground(new Color(255, 215, 0));
		lblNumber.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblNumber.setBounds(24, 37, 150, 34);
		panel.add(lblNumber);
		
		txtBrand = new JTextField();
		txtBrand.setForeground(new Color(255, 215, 0));
		txtBrand.setBounds(60, 375, 215, 25);
		panel.add(txtBrand);
		txtBrand.setColumns(10);
		
		lblPhoto = new JLabel("");
		lblPhoto.setIcon(new ImageIcon(Form.class.getResource("/resources/genericPhoto.fw.png")));
		lblPhoto.setBounds(101, 82, 130, 130);
		panel.add(lblPhoto);
		
		btnAddPhoto = new JButton("Agregar Imagen");
		btnAddPhoto.setForeground(new Color(255, 215, 0));
		btnAddPhoto.setBounds(91, 223, 150, 25);
		panel.add(btnAddPhoto);
		
		btnSave = new JButton("Guardar");
		btnSave.setForeground(new Color(255, 215, 0));
		btnSave.setBounds(222, 487, 89, 25);
		panel.add(btnSave);
		
		btnDelete = new JButton("Eliminar");
		btnDelete.setForeground(new Color(255, 215, 0));
		btnDelete.setBounds(123, 487, 89, 25);
		panel.add(btnDelete);
		
		btnNew = new JButton("+ Nuevo");
		btnNew.setForeground(new Color(255, 215, 0));
		btnNew.setBounds(24, 487, 89, 25);
		panel.add(btnNew);
		
		comboBox = new JComboBox(new String[] { "Buen estado", "Mal estado", "En reparación"});
		comboBox.setForeground(new Color(255, 215, 0));
		comboBox.setBounds(60, 428, 215, 25);
		panel.add(comboBox);	
	}
	public JTextField getTxtMachineName() {return txtMachineName;}
	public JTextField getTxtBrand() {return txtBrand;}
	public JLabel getLblNumber() {return lblNumber;}
	public JLabel getLblPhoto() {return lblPhoto;}
	public JButton getBtnAddPhoto() {return btnAddPhoto;}
	public JButton getBtnSave() {return btnSave;}
	public JButton getBtnDelete() {return btnDelete;}
	public JButton getBtnNew() {return btnNew;}
	public JComboBox getComboBox() {return comboBox;}
}
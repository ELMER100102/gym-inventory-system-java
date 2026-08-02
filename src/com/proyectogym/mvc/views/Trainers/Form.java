package com.proyectogym.mvc.views.Trainers;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JLabel;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JComboBox;
import javax.swing.JSpinner;
import java.awt.ComponentOrientation;
import javax.swing.SwingConstants;
import java.awt.FlowLayout;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.Color;
import javax.swing.ImageIcon;
import java.awt.Font;

public class Form extends JPanel {
	private DefaultTableModel modelo;
	private JTextField txtCode;
	private JTextField txtName;
	private JTextField txtSalary;
	private JTextField txtPhone;
	private JTextField txtInstitution;
	private JTextField txtSpecialty;
	private JTable table;
	private JLabel lblPhoto;
	private JButton btnAddPhoto;
	private JComboBox<String> cbxSex;
	private JButton btnNew;
	private JButton btnDelete;
	private JButton btnSave;
	private JButton btnDeleteCertificate;
	private JSpinner spnHours;
	private JButton btnAddCertificate;
	private JScrollPane scrollPane;

	/**
	 * Create the panel.
	 */
	public Form() {
		setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		TitledBorder border = BorderFactory.createTitledBorder("Datos del Entrenador");
		border.setTitleColor(new Color(255, 215, 0));
		panel.setBorder(border);
		panel.setPreferredSize(new Dimension(200, 10));
		add(panel, BorderLayout.WEST);
		panel.setLayout(null);
		
		lblPhoto = new JLabel("");
		lblPhoto.setIcon(new ImageIcon(Form.class.getResource("/resources/genericPhoto.fw.png")));
		lblPhoto.setBounds(35, 40, 130, 130);
		panel.add(lblPhoto);
		
		btnAddPhoto = new JButton("Agregar Foto");
		btnAddPhoto.setForeground(new Color(255, 215, 0));
		btnAddPhoto.setBounds(24, 199, 150, 23);
		panel.add(btnAddPhoto);
		
		JLabel lblCode = new JLabel("Codigo de Entrenador");
		lblCode.setForeground(new Color(255, 215, 0));
		lblCode.setBounds(24, 244, 150, 23);
		panel.add(lblCode);
		
		txtCode = new JTextField();
		txtCode.setForeground(new Color(255, 215, 0));
		txtCode.setBounds(24, 269, 150, 25);
		panel.add(txtCode);
		txtCode.setColumns(10);
		
		txtName = new JTextField();
		txtName.setForeground(new Color(255, 215, 0));
		txtName.setColumns(10);
		txtName.setBounds(24, 325, 150, 25);
		panel.add(txtName);
		
		JLabel lblName = new JLabel("Nombre de Entrenador");
		lblName.setForeground(new Color(255, 215, 0));
		lblName.setBounds(24, 300, 150, 23);
		panel.add(lblName);
		
		JLabel lblSexo = new JLabel("Sexo");
		lblSexo.setForeground(new Color(255, 215, 0));
		lblSexo.setBounds(24, 356, 46, 14);
		panel.add(lblSexo);
		
		cbxSex = new JComboBox(new String[] {"Masculino", "Femenino", "Prefiero no Decirlo"});
		cbxSex.setForeground(new Color(255, 215, 0));
		
		
		cbxSex.setBounds(24, 381, 150, 20);
		panel.add(cbxSex);
		
		JLabel lblSalario = new JLabel("Salario");
		lblSalario.setForeground(new Color(255, 215, 0));
		lblSalario.setBounds(24, 412, 46, 14);
		panel.add(lblSalario);
		
		txtSalary = new JTextField();
		txtSalary.setForeground(new Color(255, 215, 0));
		txtSalary.setBounds(24, 436, 150, 25);
		panel.add(txtSalary);
		txtSalary.setColumns(10);
		
		JLabel lblTelefono = new JLabel("Tel\u00E9fono");
		lblTelefono.setForeground(new Color(255, 215, 0));
		lblTelefono.setBounds(24, 467, 46, 14);
		panel.add(lblTelefono);
		
		txtPhone = new JTextField();
		txtPhone.setForeground(new Color(255, 215, 0));
		txtPhone.setBounds(24, 492, 150, 25);
		panel.add(txtPhone);
		txtPhone.setColumns(10);
		
		JPanel panel_1 = new JPanel();
		add(panel_1, BorderLayout.CENTER);
		panel_1.setLayout(new BorderLayout(0, 0));
		
		JPanel panel_2 = new JPanel();
		TitledBorder border2 = BorderFactory.createTitledBorder("Certificados");
		border2.setTitleColor(new Color(255, 215, 0));
		panel_2.setBorder(border2);
		panel_1.add(panel_2, BorderLayout.CENTER);
		panel_2.setLayout(new BorderLayout(0, 0));
		
		JPanel panel_3 = new JPanel();
		panel_3.setLayout(null);
		panel_3.setPreferredSize(new Dimension(10, 80));
		panel_2.add(panel_3, BorderLayout.NORTH);
		
		JLabel label = new JLabel("Instituci\u00F3n");
		label.setForeground(new Color(255, 215, 0));
		label.setBounds(66, 24, 77, 14);
		panel_3.add(label);
		
		JLabel label_1 = new JLabel("Especialidad");
		label_1.setForeground(new Color(255, 215, 0));
		label_1.setBounds(254, 24, 66, 14);
		panel_3.add(label_1);
		
		JLabel label_2 = new JLabel("Horas");
		label_2.setForeground(new Color(255, 215, 0));
		label_2.setBounds(438, 24, 46, 14);
		panel_3.add(label_2);
		
		btnAddCertificate = new JButton("+");
		btnAddCertificate.setFont(new Font("Tahoma", Font.BOLD, 11));
		btnAddCertificate.setForeground(new Color(255, 215, 0));
		btnAddCertificate.setBounds(564, 23, 46, 46);
		panel_3.add(btnAddCertificate);
		
		txtInstitution = new JTextField();
		txtInstitution.setForeground(new Color(255, 215, 0));
		txtInstitution.setColumns(10);
		txtInstitution.setBounds(11, 49, 173, 25);
		panel_3.add(txtInstitution);
		
		txtSpecialty = new JTextField();
		txtSpecialty.setForeground(new Color(255, 215, 0));
		txtSpecialty.setColumns(10);
		txtSpecialty.setBounds(194, 50, 173, 25);
		panel_3.add(txtSpecialty);
		
		spnHours = new JSpinner();
		spnHours.setForeground(new Color(255, 215, 0));
		spnHours.setBounds(392, 49, 117, 25);
		panel_3.add(spnHours);
		
		JPanel panel_4 = new JPanel();
		panel_2.add(panel_4, BorderLayout.SOUTH);
		panel_4.setLayout(new FlowLayout(FlowLayout.RIGHT));
		
		btnDeleteCertificate = new JButton("Eliminar");
		btnDeleteCertificate.setForeground(new Color(255, 215, 0));
		btnDeleteCertificate.setHorizontalAlignment(SwingConstants.RIGHT);
		btnDeleteCertificate.setHorizontalTextPosition(SwingConstants.LEFT);
		panel_4.add(btnDeleteCertificate);
		
		scrollPane = new JScrollPane();
		panel_2.add(scrollPane, BorderLayout.CENTER);
		
		modelo = new DefaultTableModel();
		table = new JTable(modelo) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		table.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
		table.getTableHeader().setReorderingAllowed(false);
		table.getTableHeader().setResizingAllowed(false);
		table.setForeground(new Color(255, 215, 0));
		table.getTableHeader().setForeground(new Color(255, 215, 0));
		scrollPane.setViewportView(table);
		
		JPanel panel_5 = new JPanel();
		FlowLayout flowLayout = (FlowLayout) panel_5.getLayout();
		flowLayout.setVgap(20);
		panel_5.setPreferredSize(new Dimension(10, 70));
		TitledBorder border3 = BorderFactory.createTitledBorder("");
		panel_5.setBorder(border3);
		panel_1.add(panel_5, BorderLayout.SOUTH);
		
		btnNew = new JButton("+ Nuevo");
		btnNew.setForeground(new Color(255, 215, 0));
		panel_5.add(btnNew);
		
		btnDelete = new JButton("Eliminar");
		btnDelete.setForeground(new Color(255, 215, 0));
		panel_5.add(btnDelete);
		
		btnSave = new JButton("Guardar");
		btnSave.setForeground(new Color(255, 215, 0));
		btnSave.setHorizontalAlignment(SwingConstants.RIGHT);
		btnSave.setHorizontalTextPosition(SwingConstants.CENTER);
		panel_5.add(btnSave);

	}

	public JTextField getTxtSalary() {return txtSalary;}
	public JTextField getTxtCode() {return txtCode;}
	public JTextField getTxtName() {return txtName;}
	public JTextField getTxtPhone() {return txtPhone;}
	public JTextField getTxtInstitution() {return txtInstitution;}
	public JTextField getTxtSpecialty() {return txtSpecialty;}
	public JButton getBtnAddPhoto() {return btnAddPhoto;}
	public JButton getBtnNew() {return btnNew;}
	public JButton getBtnDelete() {return btnDelete;}
	public JButton getBtnSave() {return btnSave;}
	public JButton getBtnDeleteCertificate() {return btnDeleteCertificate;}
	public JButton getBtnAddCertificate() {return btnAddCertificate;}
	public JSpinner getSpinner() {return spnHours;}
	public DefaultTableModel getModelo() {return modelo;}
	public JComboBox<String> getCbxSex() {return cbxSex;}
	public JTable getTable() {return table;}
	public JLabel getLblPhoto() {return lblPhoto;}
}

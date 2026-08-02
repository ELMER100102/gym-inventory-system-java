package com.proyectogym.mvc.views.clients;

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
import java.awt.Color;

public class Form extends JPanel {
	private DefaultTableModel modelo;
	private JDateChooser jclEntryDate;
	private JDateChooser jclDateEvaluation;
	
	private JTextField txtId;
	private JTextField txtName;
	private JTextField txtEmail;
	private JTextField txtPhone;
	private JTextField txtWeight;
	private JTable table;
	private JComboBox<String> cbxSex;
	private JButton btnNew;
	private JButton btnDelete;
	private JButton btnSave;
	private JButton btnDeletePhysicalExam;
	private JButton btnAddPhysicaExam;
	private JScrollPane scrollPane;
	private JLabel lblStatus;
	private JButton btnPayments;
	private JButton btnEmergencyContact;
	private JTextField txtHeight;
	private JTextField txtObservation;
	private JButton btnAddUser;
	private JPanel panel;
	private JPanel panel_5;

	/**
	 * Create the panel.
	 */
	public Form() {
		setLayout(new BorderLayout(0, 0));
		
		panel = new JPanel();
		TitledBorder border = BorderFactory.createTitledBorder("Datos del Cliente");
		border.setTitleColor(new Color(255, 215, 0));
		panel.setBorder(border);
		panel.setPreferredSize(new Dimension(200, 10));
		add(panel, BorderLayout.WEST);
		panel.setLayout(null);
		
		JLabel lblId = new JLabel("Cedula del Cliente");
		lblId.setForeground(new Color(255, 215, 0));
		lblId.setBounds(24, 93, 150, 23);
		panel.add(lblId);
		
		txtId = new JTextField();
		txtId.setForeground(new Color(255, 215, 0));
		txtId.setBounds(24, 127, 150, 25);
		panel.add(txtId);
		txtId.setColumns(10);
		
		txtName = new JTextField();
		txtName.setForeground(new Color(255, 215, 0));
		txtName.setColumns(10);
		txtName.setBounds(24, 62, 150, 25);
		panel.add(txtName);
		
		JLabel lblCorreo = new JLabel("Correo del Cliente");
		lblCorreo.setForeground(new Color(255, 215, 0));
		lblCorreo.setBounds(24, 158, 150, 23);
		panel.add(lblCorreo);
		
		JLabel lblSexo = new JLabel("Sexo");
		lblSexo.setForeground(new Color(255, 215, 0));
		lblSexo.setBounds(24, 223, 150, 14);
		panel.add(lblSexo);
		
		cbxSex = new JComboBox(new String[] {"Masculino", "Femenino", "Prefiero no Decirlo"});
		cbxSex.setForeground(new Color(255, 215, 0));
		
		
		cbxSex.setBounds(24, 248, 150, 25);
		panel.add(cbxSex);
		
		txtEmail = new JTextField();
		txtEmail.setForeground(new Color(255, 215, 0));
		txtEmail.setBounds(24, 192, 150, 25);
		panel.add(txtEmail);
		txtEmail.setColumns(10);
		
		JLabel lblTelefono = new JLabel("Tel\u00E9fono");
		lblTelefono.setForeground(new Color(255, 215, 0));
		lblTelefono.setBounds(24, 282, 150, 14);
		panel.add(lblTelefono);
		
		txtPhone = new JTextField();
		txtPhone.setForeground(new Color(255, 215, 0));
		txtPhone.setBounds(24, 307, 150, 25);
		panel.add(txtPhone);
		txtPhone.setColumns(10);
		
		jclEntryDate = new JDateChooser();
		jclEntryDate.setForeground(new Color(255, 215, 0));
		jclEntryDate.setBounds(24, 363, 150, 25);
		panel.add(jclEntryDate);
		
		
		
		JLabel lblNombre = new JLabel("Nombre del Cliente");
		lblNombre.setForeground(new Color(255, 215, 0));
		lblNombre.setBounds(24, 37, 150, 14);
		panel.add(lblNombre);
		
		JLabel lblFechaIngreso = new JLabel("Fecha de Ingreso");
		lblFechaIngreso.setForeground(new Color(255, 215, 0));
		lblFechaIngreso.setBounds(24, 338, 150, 14);
		panel.add(lblFechaIngreso);
		
		lblStatus = new JLabel("Estado:");
		lblStatus.setForeground(new Color(255, 215, 0));
		lblStatus.setBounds(23, 399, 151, 14);
		panel.add(lblStatus);
		
		btnPayments = new JButton("Pagos");
		btnPayments.setForeground(new Color(255, 215, 0));
		btnPayments.setBounds(19, 458, 166, 25);
		panel.add(btnPayments);
		
		btnEmergencyContact = new JButton("Contacto  Emergencia");
		btnEmergencyContact.setForeground(new Color(255, 215, 0));
		btnEmergencyContact.setBounds(19, 424, 166, 25);
		panel.add(btnEmergencyContact);
		
		btnAddUser = new JButton("Agregar Usuario");
		btnAddUser.setForeground(new Color(255, 215, 0));
		btnAddUser.setBounds(19, 492, 166, 25);
		panel.add(btnAddUser);
		
		JPanel panel_1 = new JPanel();
		add(panel_1, BorderLayout.CENTER);
		panel_1.setLayout(new BorderLayout(0, 0));
		
		JPanel panel_2 = new JPanel();
		TitledBorder border2 = BorderFactory.createTitledBorder("Evaluaciones Físicas");
		border2.setTitleColor(new Color(255, 215, 0));
		panel_2.setBorder(border2);
		panel_1.add(panel_2, BorderLayout.CENTER);
		panel_2.setLayout(new BorderLayout(0, 0));
		
		JPanel panel_3 = new JPanel();
		panel_3.setLayout(null);
		panel_3.setPreferredSize(new Dimension(10, 80));
		panel_2.add(panel_3, BorderLayout.NORTH);
		
		JLabel lblFecha = new JLabel("Fecha");
		lblFecha.setForeground(new Color(255, 215, 0));
		lblFecha.setBounds(11, 24, 77, 14);
		panel_3.add(lblFecha);
		
		JLabel lblPeso = new JLabel("Peso");
		lblPeso.setForeground(new Color(255, 215, 0));
		lblPeso.setBounds(146, 24, 66, 14);
		panel_3.add(lblPeso);
		
		btnAddPhysicaExam = new JButton("+");
		btnAddPhysicaExam.setForeground(new Color(255, 215, 0));
		btnAddPhysicaExam.setBounds(579, 24, 46, 46);
		panel_3.add(btnAddPhysicaExam);
		
		txtWeight = new JTextField();
		txtWeight.setForeground(new Color(255, 215, 0));
		txtWeight.setColumns(10);
		txtWeight.setBounds(146, 50, 66, 25);
		panel_3.add(txtWeight);
		
		jclDateEvaluation = new JDateChooser();
		jclDateEvaluation.setForeground(new Color(255, 215, 0));
		jclDateEvaluation.setBounds(11, 49, 125, 25);
		panel_3.add(jclDateEvaluation);
		
		JLabel lblEstatura = new JLabel("Estatura en Metros");
		lblEstatura.setForeground(new Color(255, 215, 0));
		lblEstatura.setBounds(222, 24, 102, 14);
		panel_3.add(lblEstatura);
		
		txtHeight = new JTextField();
		txtHeight.setForeground(new Color(255, 215, 0));
		txtHeight.setBounds(222, 50, 102, 25);
		panel_3.add(txtHeight);
		txtHeight.setColumns(10);
		
		JLabel lblObservaciones = new JLabel("Observaciones");
		lblObservaciones.setForeground(new Color(255, 215, 0));
		lblObservaciones.setBounds(334, 24, 126, 14);
		panel_3.add(lblObservaciones);
		
		txtObservation = new JTextField();
		txtObservation.setForeground(new Color(255, 215, 0));
		txtObservation.setBounds(334, 50, 136, 25);
		panel_3.add(txtObservation);
		txtObservation.setColumns(10);
		
		JPanel panel_4 = new JPanel();
		panel_2.add(panel_4, BorderLayout.SOUTH);
		panel_4.setLayout(new FlowLayout(FlowLayout.RIGHT));
		
		btnDeletePhysicalExam = new JButton("Eliminar");
		btnDeletePhysicalExam.setForeground(new Color(255, 215, 0));
		btnDeletePhysicalExam.setHorizontalAlignment(SwingConstants.RIGHT);
		btnDeletePhysicalExam.setHorizontalTextPosition(SwingConstants.LEFT);
		panel_4.add(btnDeletePhysicalExam);
		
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
		
		panel_5 = new JPanel();
		FlowLayout fl_panel_5 = (FlowLayout) panel_5.getLayout();
		fl_panel_5.setVgap(20);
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

	public void blockForUsers() {
		panel_5.remove(btnNew);
		panel_5.remove(btnDelete);
		panel_5.remove(btnSave);
		panel.remove(btnAddUser);
		panel_5.revalidate();
	    panel_5.repaint();
	}
	public DefaultTableModel getModelo() {return modelo;}
	public JDateChooser getJclEntryDate() {return jclEntryDate;}
	public JDateChooser getJclDateEvaluation() {return jclDateEvaluation;}
	public JTextField getTxtId() {return txtId;}
	public JTextField getTxtName() {return txtName;}
	public JTextField getTxtEmail() {return txtEmail;}
	public JTextField getTxtPhone() {return txtPhone;}
	public JTextField getTxtWeight() {return txtWeight;}
	public JTextField getTxtHeight() {return txtHeight;}
	public JTextField getTxtObservations() {return txtObservation;}
	public JButton getBtnAddUser() {return btnAddUser;}
	public JButton getBtnNew() {return btnNew;}
	public JButton getBtnDelete() {return btnDelete;}
	public JButton getBtnSave() {return btnSave;}
	public JButton getBtnDeletePhysicalExam() {return btnDeletePhysicalExam;}
	public JButton getBtnAddPhysicaExam() {return btnAddPhysicaExam;}
	public JButton getBtnPayments() {return btnPayments;}
	public JButton getBtnEmergencyContact() {return btnEmergencyContact;}
	public JLabel getLblStatus() {return lblStatus;}
	public JTable getTable() {return table;}
	public JComboBox<String> getCbxSex() {return cbxSex;}
}


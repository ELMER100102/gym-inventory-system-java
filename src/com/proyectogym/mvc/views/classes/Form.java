package com.proyectogym.mvc.views.classes;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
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

public class Form extends JPanel {
	private DefaultTableModel modeloClasses;
	private DefaultTableModel modeloClients;
	private JDateChooser jclDate;
	private JSpinner spnCapacity;
	private JTextField txtClassName;
	private JTextField txtTrainerCode;
	private JTable tableClasses;
	private JComboBox<String> cbxLevel;
	private JButton btnDelete;
	private JScrollPane scrollPaneClase;
	private JLabel lblCosto;
	private JLabel lblNumber;
	private JTextField txtRegistrationFee;
	private JButton btnNew;
	private JButton btnSave;
	private JLabel lblTotalRevenue;
	private JPanel panel_5;
	private JPanel panel_6;
	private JTextField txtSearchClient;
	private JButton btnAddClient;
	private JScrollPane scrollPaneClients;
	private JTable tableClients;
	private JButton btnRemoveClient;

	/**
	 * Create the panel.
	 */
	public Form() {
		setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		TitledBorder border = BorderFactory.createTitledBorder("Datos de la Clase");
		border.setTitleColor(new Color(255, 215, 0));
		panel.setBorder(border);
		panel.setPreferredSize(new Dimension(200, 10));
		add(panel, BorderLayout.WEST);
		panel.setLayout(null);
		
		JLabel lblName = new JLabel("Nombre de la Clase");
		lblName.setForeground(new Color(255, 215, 0));
		lblName.setBounds(24, 93, 150, 23);
		panel.add(lblName);
		
		txtClassName = new JTextField();
		txtClassName.setForeground(new Color(255, 215, 0));
		txtClassName.setBounds(24, 127, 150, 25);
		panel.add(txtClassName);
		txtClassName.setColumns(10);
		
		JLabel lblCapacidad = new JLabel("Capacidad");
		lblCapacidad.setForeground(new Color(255, 215, 0));
		lblCapacidad.setBounds(24, 158, 150, 23);
		panel.add(lblCapacidad);
		
		JLabel lblLevel = new JLabel("Nivel");
		lblLevel.setForeground(new Color(255, 215, 0));
		lblLevel.setBounds(24, 223, 150, 14);
		panel.add(lblLevel);
		
		spnCapacity = new JSpinner();
		spnCapacity.setForeground(new Color(255, 215, 0));
		spnCapacity.setBounds(24, 192, 150, 25);
		panel.add(spnCapacity);
		
		cbxLevel = new JComboBox(new String[] {"Principiante", "Intermedio", "Avanzado"});
		cbxLevel.setForeground(new Color(255, 215, 0));
		
		
		cbxLevel.setBounds(24, 248, 150, 25);
		panel.add(cbxLevel);
		
		JLabel lblTrainerCode = new JLabel("Codigo del Entrenador");
		lblTrainerCode.setForeground(new Color(255, 215, 0));
		lblTrainerCode.setBounds(24, 282, 150, 14);
		panel.add(lblTrainerCode);
		
		txtTrainerCode = new JTextField();
		txtTrainerCode.setForeground(new Color(255, 215, 0));
		txtTrainerCode.setBounds(24, 307, 150, 25);
		panel.add(txtTrainerCode);
		txtTrainerCode.setColumns(10);
		
		jclDate = new JDateChooser();
		jclDate.setForeground(new Color(255, 215, 0));
		jclDate.setBounds(24, 363, 150, 25);
		panel.add(jclDate);
		
		
		
		lblNumber = new JLabel("Clases #");
		lblNumber.setForeground(new Color(255, 215, 0));
		lblNumber.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblNumber.setBounds(24, 37, 150, 34);
		panel.add(lblNumber);
		
		JLabel lblFecha = new JLabel("Fecha de la Clase");
		lblFecha.setForeground(new Color(255, 215, 0));
		lblFecha.setBounds(24, 338, 150, 14);
		panel.add(lblFecha);
		
		lblCosto = new JLabel("Costo de la clase");
		lblCosto.setForeground(new Color(255, 215, 0));
		lblCosto.setBounds(23, 399, 151, 14);
		panel.add(lblCosto);
		
		txtRegistrationFee = new JTextField();
		txtRegistrationFee.setForeground(new Color(255, 215, 0));
		txtRegistrationFee.setBounds(24, 424, 150, 25);
		panel.add(txtRegistrationFee);
		txtRegistrationFee.setColumns(10);
		
		JPanel panel_1 = new JPanel();
		add(panel_1, BorderLayout.CENTER);
		panel_1.setLayout(new BorderLayout(0, 0));
		
		JPanel panel_2 = new JPanel();
		panel_2.setPreferredSize(new Dimension(10, 200));
		TitledBorder border2 = BorderFactory.createTitledBorder("Clientes Inscritos");
		border2.setTitleColor(new Color(255, 215, 0));
		panel_2.setBorder(border2);
		panel_1.add(panel_2, BorderLayout.CENTER);
		panel_2.setLayout(new BorderLayout(0, 0));
		
		JPanel panel_3 = new JPanel();
		panel_2.add(panel_3, BorderLayout.SOUTH);
		panel_3.setLayout(new FlowLayout(FlowLayout.RIGHT));
		
		btnNew = new JButton("+ Nuevo");
		btnNew.setForeground(new Color(255, 215, 0));
		panel_3.add(btnNew);
		
		btnDelete = new JButton("Eliminar");
		btnDelete.setForeground(new Color(255, 215, 0));
		btnDelete.setHorizontalAlignment(SwingConstants.RIGHT);
		btnDelete.setHorizontalTextPosition(SwingConstants.LEFT);
		panel_3.add(btnDelete);
		
		btnSave = new JButton("Guardar");
		btnSave.setForeground(new Color(255, 215, 0));
		panel_3.add(btnSave);
		
		scrollPaneClase = new JScrollPane();
		panel_2.add(scrollPaneClase, BorderLayout.CENTER);
		
		modeloClasses = new DefaultTableModel();
		tableClasses = new JTable(modeloClasses) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tableClasses.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
		tableClasses.getTableHeader().setReorderingAllowed(false);
		tableClasses.getTableHeader().setResizingAllowed(false);
		tableClasses.setForeground(new Color(255, 215, 0));
		tableClasses.getTableHeader().setForeground(new Color(255, 215, 0));
		scrollPaneClase.setViewportView(tableClasses);
		
		JPanel panel_4 = new JPanel();
		panel_4.setPreferredSize(new Dimension(10, 200));
		TitledBorder border3 = BorderFactory.createTitledBorder("");
		panel_4.setBorder(border3);
		panel_1.add(panel_4, BorderLayout.SOUTH);

		TitledBorder border4 = BorderFactory.createTitledBorder("Agregar Cliente");
		border4.setTitleColor(new Color(255, 215, 0));
		panel_4.setBorder(border4);
		panel_4.setLayout(new BorderLayout(0, 0));
		
		lblTotalRevenue = new JLabel("Total Generado: \u20A1");
		lblTotalRevenue.setPreferredSize(new Dimension(88, 25));
		lblTotalRevenue.setForeground(new Color(255, 215, 0));
		lblTotalRevenue.setFont(new Font("Tahoma", Font.PLAIN, 14));
		panel_4.add(lblTotalRevenue, BorderLayout.SOUTH);
		
		panel_5 = new JPanel();
		panel_4.add(panel_5, BorderLayout.CENTER);
		panel_5.setLayout(new BorderLayout(0, 0));
		
		panel_6 = new JPanel();
		panel_6.setPreferredSize(new Dimension(10, 40));
		panel_5.add(panel_6, BorderLayout.NORTH);
		panel_6.setLayout(null);
		
		JLabel lblAgregarCliente = new JLabel("Buscar:");
		lblAgregarCliente.setForeground(new Color(255, 215, 0));
		lblAgregarCliente.setBounds(5, 9, 54, 14);
		panel_6.add(lblAgregarCliente);
		
		txtSearchClient = new JTextField();
		txtSearchClient.setForeground(new Color(255, 215, 0));
		txtSearchClient.setBounds(69, 6, 234, 25);
		panel_6.add(txtSearchClient);
		txtSearchClient.setColumns(10);
		
		btnAddClient = new JButton("+");
		btnAddClient.setForeground(new Color(255, 215, 0));
		btnAddClient.setBounds(532, 6, 41, 28);
		panel_6.add(btnAddClient);
		
		btnRemoveClient = new JButton("-");
		btnRemoveClient.setForeground(new Color(255, 215, 0));
		btnRemoveClient.setBounds(583, 6, 41, 28);
		panel_6.add(btnRemoveClient);
		
		scrollPaneClients = new JScrollPane();
		panel_5.add(scrollPaneClients, BorderLayout.CENTER);
		
		modeloClients = new DefaultTableModel();
		tableClients = new JTable(modeloClients) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tableClients.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
		tableClients.getTableHeader().setReorderingAllowed(false);
		tableClients.getTableHeader().setResizingAllowed(false);
		tableClients.setForeground(new Color(255, 215, 0));
		tableClients.getTableHeader().setForeground(new Color(255, 215, 0));
		scrollPaneClients.setViewportView(tableClients);
	}

	public DefaultTableModel getModeloClasses() {return modeloClasses;}
	public JButton getBtnRemoveClient() {return btnRemoveClient;}
	public DefaultTableModel getModeloClients() {return modeloClients;}
	public JDateChooser getJclDate() {return jclDate;}
	public JSpinner getSpnCapacity() {return spnCapacity;}
	public JTextField getTxtClassName() {return txtClassName;}
	public JTextField getTxtTrainerCode() {return txtTrainerCode;}
	public JTable getTableClasses() {return tableClasses;}
	public JComboBox<String> getCbxLevel() {return cbxLevel;}
	public JButton getBtnDelete() {return btnDelete;}
	public JScrollPane getScrollPaneClase() {return scrollPaneClase;}
	public JLabel getLblCosto() {return lblCosto;}
	public JLabel getLblNumber() {return lblNumber;}
	public JTextField getTxtRegistrationFee() {return txtRegistrationFee;}
	public JButton getBtnNew(){return btnNew;}
	public JButton getBtnSave() {return btnSave;}
	public JLabel getLblTotalRevenue() {return lblTotalRevenue;}
	public JPanel getPanel_5() {return panel_5;}
	public JPanel getPanel_6() {return panel_6;}
	public JTextField getTxtSearchClient() {return txtSearchClient;}
	public JButton getBtnAddClient() {return btnAddClient;}
	public JScrollPane getScrollPaneClients() {return scrollPaneClients;}
	public JTable getTableClients() {return tableClients;}
}
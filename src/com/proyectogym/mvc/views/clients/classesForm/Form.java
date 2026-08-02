package com.proyectogym.mvc.views.clients.classesForm;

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
	private JTable tableClasses;
	private JButton btnWithdraw;
	private JScrollPane scrollPaneClase;
	private JButton btnSeeProfile;

	/**
	 * Create the panel.
	 */
	public Form() {
		setLayout(new BorderLayout(0, 0));		
		JPanel panel_1 = new JPanel();
		add(panel_1, BorderLayout.CENTER);
		panel_1.setLayout(new BorderLayout(0, 0));
		
		JPanel panel_2 = new JPanel();
		panel_2.setPreferredSize(new Dimension(10, 200));
		TitledBorder border = BorderFactory.createTitledBorder("Clases Inscritas");
		border.setTitleColor(new Color(255, 215, 0));
		panel_2.setBorder(border);
		panel_1.add(panel_2, BorderLayout.CENTER);
		panel_2.setLayout(new BorderLayout(0, 0));
		
		JPanel panel_3 = new JPanel();
		panel_2.add(panel_3, BorderLayout.SOUTH);
		panel_3.setLayout(new FlowLayout(FlowLayout.RIGHT));
		
		btnSeeProfile = new JButton("Ver Perfil");
		btnSeeProfile.setForeground(new Color(255, 215, 0));
		panel_3.add(btnSeeProfile);
		
		btnWithdraw = new JButton("- Retirar");
		btnWithdraw.setForeground(new Color(255, 215, 0));
		btnWithdraw.setHorizontalAlignment(SwingConstants.RIGHT);
		btnWithdraw.setHorizontalTextPosition(SwingConstants.LEFT);
		panel_3.add(btnWithdraw);
		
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
		TitledBorder border3 = BorderFactory.createTitledBorder("");

		TitledBorder border4 = BorderFactory.createTitledBorder("Agregar Cliente");
		
		modeloClients = new DefaultTableModel();
	}

	public DefaultTableModel getModeloClasses() {return modeloClasses;}
	public void setModeloClasses(DefaultTableModel modeloClasses) {this.modeloClasses = modeloClasses;}
	public DefaultTableModel getModeloClients() {return modeloClients;}
	public void setModeloClients(DefaultTableModel modeloClients) {this.modeloClients = modeloClients;}
	public JTable getTableClasses() {return tableClasses;}
	public void setTableClasses(JTable tableClasses) {this.tableClasses = tableClasses;}
	public JButton getBtnWithdraw() {return btnWithdraw;}
	public void setBtnDeleteCertificate(JButton btnDeleteCertificate) {this.btnWithdraw = btnDeleteCertificate;}
	public JScrollPane getScrollPaneClase() {return scrollPaneClase;}
	public void setScrollPaneClase(JScrollPane scrollPaneClase) {this.scrollPaneClase = scrollPaneClase;}
	public JButton getBtnSeeProfile() {return btnSeeProfile;}	
}



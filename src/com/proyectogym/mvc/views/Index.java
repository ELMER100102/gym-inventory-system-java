package com.proyectogym.mvc.views;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import java.awt.FlowLayout;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

public class Index extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField txtSearch;
	private JButton btnNew;
	private JButton btnUpdate;
	private JButton btnDelete;
	private JScrollPane scrollPane;
	private JTable table;
	private DefaultTableModel modelo;

	public Index() {
		setBorder(new EmptyBorder(20, 20, 20, 20));
		setLayout(new BorderLayout(0, 0));
		TitledBorder border = BorderFactory.createTitledBorder("Lista General");
		border.setTitleColor(new Color(255, 215, 0));
		setBorder(border);
		JPanel panel = new JPanel();
		FlowLayout flowLayout = (FlowLayout) panel.getLayout();
		flowLayout.setAlignment(FlowLayout.LEFT);
		add(panel, BorderLayout.NORTH);

		JLabel lblBuscar = new JLabel("Buscar");
		lblBuscar.setForeground(new Color(255, 215, 0));
		panel.add(lblBuscar);

		txtSearch = new JTextField();
		txtSearch.setForeground(new Color(255, 215, 0));
		panel.add(txtSearch);
		txtSearch.setColumns(10);

		JPanel panel_1 = new JPanel();
		FlowLayout flowLayout_1 = (FlowLayout) panel_1.getLayout();
		flowLayout_1.setAlignment(FlowLayout.LEFT);
		add(panel_1, BorderLayout.SOUTH);

		btnNew = new JButton(" + Nuevo");
		btnNew.setForeground(new Color(255, 215, 0));
		panel_1.add(btnNew);

		btnUpdate = new JButton("Editar");
		btnUpdate.setForeground(new Color(255, 215, 0));
		panel_1.add(btnUpdate);

		btnDelete = new JButton("Eliminar");
		btnDelete.setForeground(new Color(255, 215, 0));
		panel_1.add(btnDelete);

		JPanel panel_2 = new JPanel();
		add(panel_2, BorderLayout.CENTER);
		panel_2.setLayout(new BorderLayout(0, 0));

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
	}

	public JButton getBtnNew() {return btnNew;}
	public JButton getBtnUpdate() {return btnUpdate;}
	public JButton getBtnDelete() {return btnDelete;}
	public JTable getTable() {return table;}
	public JTextField gettSearch() {return txtSearch;}
	public DefaultTableModel getModelo() {return modelo;}
}


package com.proyectogym.mvc.views.clients;

import javax.swing.JPanel;
import javax.swing.JLabel;
import java.awt.BorderLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JDateChooser;

import java.awt.ComponentOrientation;
import java.awt.FlowLayout;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import java.awt.Color;

public class Payment extends JPanel {
	private DefaultTableModel modelo;
	private JDateChooser jclDate;
	private JButton btnReturn;
	private JLabel lblTotalPaid;
	private JTable table;
	private JTextField txtAmountDue;
	private JButton btnAddpayment;
	private JComboBox<String> cbxPayMethod;
	private JScrollPane scrollPane;
	private JButton btnDelete;
	private JTextField txtPaymentReason;

	/**
	 * Create the panel.
	 */
	public Payment() {
		setLayout(new BorderLayout(0, 0));
		TitledBorder border = BorderFactory.createTitledBorder("Pagos");
		border.setTitleColor(new Color(255, 215, 0));
		setBorder(border);
		JPanel panel = new JPanel();
		panel.setPreferredSize(new Dimension(10, 70));
		add(panel, BorderLayout.NORTH);
		panel.setLayout(null);

		JLabel lblMetodo = new JLabel("Metodo");
		lblMetodo.setForeground(new Color(255, 215, 0));
		lblMetodo.setBounds(29, 11, 94, 14);
		panel.add(lblMetodo);

		btnAddpayment = new JButton("+");
		btnAddpayment.setForeground(new Color(255, 215, 0));

		btnAddpayment.setBounds(768, 18, 46, 46);
		panel.add(btnAddpayment);

		JLabel lblMonto = new JLabel("Monto");
		lblMonto.setForeground(new Color(255, 215, 0));
		lblMonto.setBounds(133, 11, 78, 14);
		panel.add(lblMonto);

		JLabel lblFecha = new JLabel("Fecha");
		lblFecha.setForeground(new Color(255, 215, 0));
		lblFecha.setBounds(283, 11, 46, 14);
		panel.add(lblFecha);

		jclDate = new JDateChooser();
		jclDate.setForeground(new Color(255, 215, 0));
		jclDate.setBounds(283, 36, 167, 25);
		panel.add(jclDate);

		txtAmountDue = new JTextField();
		txtAmountDue.setForeground(new Color(255, 215, 0));
		txtAmountDue.setBounds(133, 36, 140, 25);
		panel.add(txtAmountDue);
		txtAmountDue.setColumns(10);

		cbxPayMethod = new JComboBox(new String[] { "Efectivo", "Sinpe", "Tarjeta" });
		cbxPayMethod.setForeground(new Color(255, 215, 0));
		cbxPayMethod.setBounds(24, 36, 99, 25);
		panel.add(cbxPayMethod);
		
		JLabel lblMotivo = new JLabel("Motivo");
		lblMotivo.setForeground(new Color(255, 215, 0));
		lblMotivo.setBounds(459, 11, 46, 14);
		panel.add(lblMotivo);
		
		txtPaymentReason = new JTextField();
		txtPaymentReason.setForeground(new Color(255, 215, 0));
		txtPaymentReason.setBounds(460, 36, 167, 25);
		panel.add(txtPaymentReason);
		txtPaymentReason.setColumns(10);

		JPanel panel_1 = new JPanel();
		add(panel_1, BorderLayout.CENTER);
		panel_1.setLayout(new BorderLayout(0, 0));

		scrollPane = new JScrollPane();
		panel_1.add(scrollPane, BorderLayout.CENTER);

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

		JPanel panel_2 = new JPanel();
		panel_2.setPreferredSize(new Dimension(10, 50));
		panel_2.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
		add(panel_2, BorderLayout.SOUTH);
		panel_2.setLayout(null);

		btnReturn = new JButton("Regresar");
		btnReturn.setForeground(new Color(255, 215, 0));
		btnReturn.setBounds(10, 11, 101, 25);
		btnReturn.setHorizontalTextPosition(SwingConstants.CENTER);
		panel_2.add(btnReturn);

		lblTotalPaid = new JLabel("Total Pagado:");
		lblTotalPaid.setForeground(new Color(255, 215, 0));
		lblTotalPaid.setBounds(121, 15, 311, 25);
		lblTotalPaid.setHorizontalTextPosition(SwingConstants.LEFT);
		lblTotalPaid.setHorizontalAlignment(SwingConstants.LEFT);
		panel_2.add(lblTotalPaid);
		
		btnDelete = new JButton("Eliminar");
		btnDelete.setForeground(new Color(255, 215, 0));
		btnDelete.setBounds(743, 11, 89, 23);
		panel_2.add(btnDelete);
	}
	public DefaultTableModel getModelo() {return modelo;}
	public JDateChooser getJclDate() {return jclDate;}
	public JButton getBtnReturn() {return btnReturn;}
	public JButton getBtnAddpayment() {return btnAddpayment;}
	public JButton getBtnDelete() {return btnDelete;}
	public JLabel getLblTotalPaid() {return lblTotalPaid;}
	public JTable getTable() {return table;}
	public JTextField getTxtAmountDue() {return txtAmountDue;}
	public JTextField getTxtPaymentReason() {return txtPaymentReason;}
	public JComboBox<String> getCbxPayMethod() {return cbxPayMethod;}
}

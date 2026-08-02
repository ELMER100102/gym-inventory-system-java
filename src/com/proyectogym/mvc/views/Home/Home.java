package com.proyectogym.mvc.views.Home;

import javax.swing.JPanel;
import javax.swing.border.TitledBorder;
import com.toedter.calendar.JDateChooser;
import java.awt.BorderLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import java.awt.Dimension;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.FlowLayout;
import java.awt.Color;
import javax.swing.ImageIcon;

public class Home extends JPanel {
	private JDateChooser jclStartDate;
	private JDateChooser jclEndDate;
	private JButton btnClient;
	private JButton btnTrainer;
	private JButton btnClass;
	private JButton btnMachine;
	private JLabel lblTotal;
	private JPanel panel_2;
	private JLabel lblTotalCash;
	private JLabel lblTotalSinpe;
	private JLabel lblTotalCard;
	private JLabel lblTotalRevenue;
	private JButton btnFilter;

	/**
	 * Create the panel.
	 */
	public Home() {
		setLayout(new BorderLayout(0, 0));
		TitledBorder border1 = BorderFactory.createTitledBorder("");
		this.setBorder(border1);
		JPanel panel = new JPanel();
		FlowLayout flowLayout = (FlowLayout) panel.getLayout();
		flowLayout.setVgap(14);
		flowLayout.setHgap(10);
		panel.setPreferredSize(new Dimension(10, 50));
		add(panel, BorderLayout.NORTH);

		btnClient = new JButton("+ Cliente");
		btnClient.setForeground(new Color(255, 215, 0));
		panel.add(btnClient);

		btnTrainer = new JButton("+ Entrenador");
		btnTrainer.setForeground(new Color(255, 215, 0));
		panel.add(btnTrainer);

		btnClass = new JButton("+ Clase");
		btnClass.setForeground(new Color(255, 215, 0));
		panel.add(btnClass);

		btnMachine = new JButton("+ Maquina");
		btnMachine.setForeground(new Color(255, 215, 0));
		panel.add(btnMachine);

		JPanel panel_1 = new JPanel();
		TitledBorder border2 = BorderFactory.createTitledBorder("Ganancia Por Rango de Fechas");
		border2.setTitleColor(new Color(255, 215, 0));
		panel_1.setBorder(border2);
		panel_1.setPreferredSize(new Dimension(10, 100));
		add(panel_1, BorderLayout.SOUTH);
		panel_1.setLayout(null);

		jclStartDate = new JDateChooser();
		jclStartDate.setForeground(new Color(255, 215, 0));
		jclStartDate.setBounds(10, 49, 145, 25);
		panel_1.add(jclStartDate);

		jclEndDate = new JDateChooser();
		jclEndDate.setForeground(new Color(255, 215, 0));
		jclEndDate.setBounds(161, 49, 145, 25);
		panel_1.add(jclEndDate);

		JLabel lblInicio = new JLabel("Fecha de Inicio");
		lblInicio.setForeground(new Color(255, 215, 0));
		lblInicio.setBounds(20, 24, 183, 14);
		panel_1.add(lblInicio);

		JLabel lblFechaDeFin = new JLabel("Fecha de Fin");
		lblFechaDeFin.setForeground(new Color(255, 215, 0));
		lblFechaDeFin.setBounds(161, 24, 193, 14);
		panel_1.add(lblFechaDeFin);

		lblTotal = new JLabel("Total: \u20A1");
		lblTotal.setForeground(new Color(255, 215, 0));
		lblTotal.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblTotal.setBounds(428, 49, 224, 25);
		panel_1.add(lblTotal);

		btnFilter = new JButton("Filtrar");
		btnFilter.setForeground(new Color(255, 215, 0));
		btnFilter.setBounds(316, 51, 89, 25);
		panel_1.add(btnFilter);

		panel_2 = new JPanel();
		TitledBorder border3 = BorderFactory.createTitledBorder("Ganancias Totales");
		border3.setTitleColor(new Color(255, 215, 0));
		panel_2.setBorder(border3);
		add(panel_2, BorderLayout.CENTER);
		panel_2.setLayout(null);

		lblTotalCash = new JLabel("Total pagado en Efectivo: \u20A1");
		lblTotalCash.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblTotalCash.setForeground(new Color(255, 215, 0));
		lblTotalCash.setBounds(34, 30, 622, 25);
		panel_2.add(lblTotalCash);

		lblTotalSinpe = new JLabel("Total pagado en Sinpe: \u20A1");
		lblTotalSinpe.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblTotalSinpe.setForeground(new Color(255, 215, 0));
		lblTotalSinpe.setBounds(34, 55, 622, 25);
		panel_2.add(lblTotalSinpe);

		lblTotalCard = new JLabel("Total pagado con Tarjeta: \u20A1");
		lblTotalCard.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblTotalCard.setForeground(new Color(255, 215, 0));
		lblTotalCard.setBounds(34, 80, 622, 25);
		panel_2.add(lblTotalCard);

		lblTotalRevenue = new JLabel("Ganancia Total: \u20A1");
		lblTotalRevenue.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblTotalRevenue.setForeground(new Color(255, 215, 0));
		lblTotalRevenue.setBounds(34, 130, 622, 25);
		panel_2.add(lblTotalRevenue);
	}

	public JLabel getLblTotal() {return lblTotal;}
	public JLabel getLblTotalCash() {return lblTotalCash;}
	public JLabel getLblTotalSinpe() {return lblTotalSinpe;}
	public JLabel getLblTotalCard() {return lblTotalCard;}
	public JLabel getLblTotalRevenue() {return lblTotalRevenue;}
	public JDateChooser getJclStartDate() {return jclStartDate;}
	public JDateChooser getJclEndDate() {return jclEndDate;}
	public JButton getBtnClient() {return btnClient;}
	public JButton getBtnTrainer() {return btnTrainer;}
	public JButton getBtnClass() {return btnClass;}
	public JButton getBtnMachine() {return btnMachine;}
	public JButton getBtnFilter() {return btnFilter;}
}

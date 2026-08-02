package com.proyectogym.mvc.views;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

import java.awt.Dimension;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Image;
import java.awt.ComponentOrientation;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import java.awt.Color;

public class MainView extends JFrame {

	private JPanel contentPane;
	private JPanel pnlContent;
	private JLabel lblTitle;
	private JButton btnMaquinas;
	private JButton btnClases;
	private JButton btnClientes;
	private JButton btnEntrenadores;
	private JButton btnInicio;
	private JPanel panelButtons;

	/**
	 * Create the frame.
	 */
	public MainView() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1070, 623);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		panelButtons = new JPanel();
		TitledBorder border = BorderFactory.createTitledBorder("");
		panelButtons.setBorder(border);
		panelButtons.setPreferredSize(new Dimension(200, 10));
		contentPane.add(panelButtons, BorderLayout.WEST);
		panelButtons.setLayout(null);
		
		JLabel lblLogo = new JLabel("");
		lblLogo.setBounds(39, 33, 120, 110);
		setImagen("logo.png", lblLogo);
		panelButtons.add(lblLogo);
		
		btnInicio = new JButton("inicio");
		btnInicio.setForeground(new Color(255, 215, 0));
		btnInicio.setBounds(10, 176, 180, 34);
		panelButtons.add(btnInicio);
		
		btnEntrenadores = new JButton("Entrenadores");
		btnEntrenadores.setForeground(new Color(255, 215, 0));
		btnEntrenadores.setBounds(10, 221, 180, 34);
		panelButtons.add(btnEntrenadores);
		
		btnClientes = new JButton("Clientes");
		btnClientes.setForeground(new Color(255, 215, 0));
		btnClientes.setBounds(10, 266, 180, 34);
		panelButtons.add(btnClientes);
		
		btnClases = new JButton("Clases");
		btnClases.setForeground(new Color(255, 215, 0));
		btnClases.setBounds(10, 311, 180, 34);
		panelButtons.add(btnClases);
		
		btnMaquinas = new JButton("Maquinas");
		btnMaquinas.setForeground(new Color(255, 215, 0));
		btnMaquinas.setBounds(10, 356, 180, 34);
		panelButtons.add(btnMaquinas);
		
		pnlContent = new JPanel();
		contentPane.add(pnlContent, BorderLayout.CENTER);
		pnlContent.setLayout(new BorderLayout(0, 0));
		TitledBorder border2 = BorderFactory.createTitledBorder("");
		
		lblTitle = new JLabel("Gestor de Gimnasio");
		lblTitle.setPreferredSize(new Dimension(92, 40));
		contentPane.add(lblTitle, BorderLayout.NORTH);
		lblTitle.setForeground(new Color(255, 215, 0));
		lblTitle.setBorder(border2);
		lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitle.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
		lblTitle.setFont(new Font("Bell MT", Font.BOLD, 20));
	}

	public void init() {
		setTitle("Gold's Gym");
		setLocationRelativeTo(null);
		setVisible(true);
	}

	public void setContenido(JComponent c, String titulo) {
		lblTitle.setText(titulo);
		pnlContent.removeAll();
		pnlContent.add(c, BorderLayout.CENTER);
		pnlContent.revalidate();
		pnlContent.repaint();
	}

	public void setImagen(String archivo, JLabel l) {
		int w = l.getWidth();
		int h = l.getHeight();
		l.setIcon(getImagenEscalada(archivo, w, h));
	}
	
	public void blockOperator() {
	    panelButtons.remove(btnInicio);
	    btnEntrenadores.setBounds(10, 143, 180, 34);
	    btnClientes.setBounds(10, 188, 180, 34);
	    btnClases.setBounds(10, 233, 180, 34); 
	    btnMaquinas.setBounds(10, 278, 180, 34);
	    panelButtons.revalidate();
	    panelButtons.repaint();
	}
	public void blockClients() {
		panelButtons.remove(btnEntrenadores);
		panelButtons.remove(btnMaquinas);
		panelButtons.remove(btnInicio);
		btnClientes.setBounds(10, 143, 180, 34);
	    btnClases.setBounds(10, 188, 180, 34);
		panelButtons.revalidate();
		panelButtons.repaint();
	}
	
	// ESCALAR EL TAMAÑO DE UNA IMAGEN
	public ImageIcon getImagenEscalada(String archivo, int ancho, int alto) {

		ImageIcon icon = new ImageIcon(getClass().getResource("/resources/" + archivo));

		Image img = icon.getImage();
		Image imgEscalada = img.getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);

		return new ImageIcon(imgEscalada);
	}
	
	public JButton getBtnMaquinas() {return btnMaquinas;}
	public JButton getBtnClases() {return btnClases;}
	public JButton getBtnClientes() {return btnClientes;}
	public JButton getBtnEntrenadores() {return btnEntrenadores;}
	public JButton getBtnInicio() {return btnInicio;}
}

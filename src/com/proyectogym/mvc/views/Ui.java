package com.proyectogym.mvc.views;

import javax.swing.JOptionPane;

public class Ui {
	public static void error(String msg) {
		JOptionPane.showMessageDialog(null, msg, "Error", JOptionPane.ERROR_MESSAGE);
	}

	public static void warning(String msg) {
		JOptionPane.showMessageDialog(null, msg, "Advertencia", JOptionPane.WARNING_MESSAGE);
	}

	public static void success(String msg) {
		JOptionPane.showMessageDialog(null, msg, "Exito", JOptionPane.INFORMATION_MESSAGE);
	}
}

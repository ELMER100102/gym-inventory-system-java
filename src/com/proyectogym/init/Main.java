package com.proyectogym.init;

import java.awt.Color;

import javax.swing.UIManager;

import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.intellijthemes.FlatArcIJTheme;
import com.formdev.flatlaf.themes.FlatMacDarkLaf;
import com.proyectogym.mvc.controllers.LoginController;
import com.proyectogym.mvc.controllers.MainController;
import com.proyectogym.mvc.views.MainView;
import com.proyectogym.mvc.views.Ui;

public class Main {

	public static void main(String[] args) {
		try {
			UIManager.put("Component.focusColor", new java.awt.Color(255, 215, 0));
			UIManager.put("Button.default.background", new java.awt.Color(255, 215, 0));
			UIManager.put("Button.default.foreground", java.awt.Color.BLACK);
			FlatMacDarkLaf.setup();
			// new MainController(1).init();
			new LoginController().init();
		} catch (Exception e) {
			Ui.error("Error al iniciar la aplicacion: " + e.getMessage());
		}
	}
}

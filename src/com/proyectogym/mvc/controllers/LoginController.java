package com.proyectogym.mvc.controllers;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import com.proyectogym.mvc.models.dao.UserDAO;
import com.proyectogym.mvc.models.vo.User;
import com.proyectogym.mvc.views.LoginView;
import com.proyectogym.mvc.views.Ui;

public class LoginController {
	private LoginView vista;
	private UserDAO userDAO;

	public LoginController() {
		this.vista = new LoginView();
		this.userDAO = new UserDAO();

		this.vista.getBtnJoin().addActionListener(e->{
			String username = vista.getTxtUser().getText().trim();
			String password = new String(vista.getTxtPass().getPassword());

			if (username.isEmpty() || password.isEmpty()) {
				Ui.warning("Por favor, complete todos los campos.");
				return;
			}
			User loggedUser = userDAO.validateUser(username, password);

			if (loggedUser != null) {
				MainController mc = new MainController(loggedUser);
				mc.init();

				vista.dispose();
			} else {
				Ui.error("Usuario o contraseña incorrectos.");
			}
		});
	}

	public void init() {
		vista.setVisible(true);
	}
}
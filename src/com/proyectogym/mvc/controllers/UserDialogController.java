package com.proyectogym.mvc.controllers;

import com.proyectogym.mvc.models.dao.UserDAO;
import com.proyectogym.mvc.models.vo.Client;
import com.proyectogym.mvc.models.vo.User;
import com.proyectogym.mvc.views.Ui;
import com.proyectogym.mvc.views.clients.ShowUserDialog;

public class UserDialogController {

	private ClientsController clients;
	private UserDAO dao;

	public UserDialogController(ClientsController clients) {
		this.clients = clients;
		this.dao = new UserDAO();
	};
	
	
	public void openShowUserDialog(Client client) {
		/*if (cliente.getIdUsuario() != 0) {
			Ui.warning("Este cliente ya tiene usuario asignado.");
			return;
		}*/

		ShowUserDialog dialog = new ShowUserDialog(null);

		dialog.getTxtUser().setText(client.getIdCard());
		dialog.getTxtUser().setEditable(false);

		dialog.getBtnSave().addActionListener(e -> {
			String username = dialog.getTxtUser().getText().trim();
			String password = new String(dialog.getTxtPass().getPassword());
			String confirm = new String(dialog.getTxtConfirm().getPassword());

			if (password.isEmpty()) {
				Ui.warning("Ingrese una contraseña.");
				return;
			}
			if (!password.equals(confirm)) {
				Ui.warning("Las contraseñas no coinciden.");
				return;
			}
			if (password.length() < 4) {
				Ui.warning("La contraseña debe tener al menos 4 caracteres.");
				return;
			}

			if (!dao.insert(new User(username, password, 3)))
				return;

			User saved = dao.validateUser(username, password);
			if (saved == null)
				return;

			Client updated = new Client(client.getId(), client.getName(), client.getEMail(),
					client.getEntryDate(), client.getGender(), client.getPhone(), client.getIdCard(),
					client.isStatus(), saved.getIdUsuario());
			clients.getDao().update(updated, client.getId());
			Ui.success("Usuario creado con cédula: " + username);
			dialog.dispose();
		});

		dialog.setVisible(true);
	}
}

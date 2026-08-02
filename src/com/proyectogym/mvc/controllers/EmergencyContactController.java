package com.proyectogym.mvc.controllers;

import com.proyectogym.mvc.models.dao.EmergencyContactDAO;
import com.proyectogym.mvc.models.vo.Client;
import com.proyectogym.mvc.models.vo.EmergencyContact;
import com.proyectogym.mvc.views.Ui;

public class EmergencyContactController {

	private ClientsController clients;
	private EmergencyContactDAO dao;

	public EmergencyContactController(ClientsController clients) {
		this.clients = clients;
		this.dao = new EmergencyContactDAO();
	}
	
	public void openEmergencyContact(Client client) {
		com.proyectogym.mvc.views.clients.EmergencyContact v = new com.proyectogym.mvc.views.clients.EmergencyContact();

		EmergencyContact ec = dao.getItem(client.getId());
		if (ec != null) {
			v.getTxtName().setText(ec.getName());
			v.getTxtPhone().setText(ec.getPhone());
		}

		v.getBtnSave().addActionListener(e -> {
			String name = v.getTxtName().getText().trim();
			String phone = v.getTxtPhone().getText().trim();

			if (name.isEmpty() || phone.isEmpty()) {
				Ui.warning("Complete todos los campos.");
				return;
			}

			EmergencyContact contact = new EmergencyContact(client.getId(), name, phone);

			if (ec == null) {
				dao.insert(contact);
			} else {
				dao.update(contact, client.getId());
			}
			Ui.success("Contacto guardado.");
			clients.form(client, false);
		});

		v.getBtnReturn().addActionListener(e -> clients.form(client, false));

		clients.getMc().getVp().setContenido(v, "Contacto de Emergencia");
	}
}

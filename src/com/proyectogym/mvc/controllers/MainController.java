package com.proyectogym.mvc.controllers;

import com.proyectogym.mvc.models.vo.User;
import com.proyectogym.mvc.views.MainView;
import com.proyectogym.mvc.views.Ui;
import com.proyectogym.mvc.views.Home.Home;
import com.proyectogym.mvc.views.Trainers.Form;
import com.proyectogym.mvc.views.clients.classesForm.Index;

public class MainController {
	public int rol;

	private MainView vp;
	private EquipmentController equipments;
	private TrainerController trainers;
	private GymClassController gymClasses;
	private ClientsController clients;
	private ClientUserController clientUser;
	private HomeController home;
	private User loggedUser;

	public MainController(User user) {
		this.rol = user.getRol();
		this.loggedUser = user;
		vp = new MainView();
		equipments = new EquipmentController(this);
		trainers = new TrainerController(this);
		gymClasses = new GymClassController(this);
		clients = new ClientsController(this);
		home = new HomeController(this);
		
	}

	public void init() {
		switch (rol) {
		case 1:
			vp.init();
	        btnsController();
	        home.init();
	        break;
		case 2:
			vp.init();
			vp.blockOperator();
			btnsController();
			clients.index();
			break;
		case 3:
			vp.init();
			vp.blockClients();
			btnsForClients();
			clientUser = new ClientUserController(this, loggedUser.getUsername());
	        clientUser.index();
			break;
		default:
			Ui.error("Usuario no encontrado");
		}

	}

	public void btnsController() {
		vp.getBtnInicio().addActionListener(e -> {
			home.init();
		});
		vp.getBtnEntrenadores().addActionListener(e -> {
			trainers.index();
		});
		vp.getBtnClientes().addActionListener(e -> {
			clients.index();
		});
		vp.getBtnClases().addActionListener(e -> {
			gymClasses.index();
		});
		vp.getBtnMaquinas().addActionListener(e -> {
			equipments.index();
		});
	}

	public void btnsForClients() {
		vp.getBtnClientes().addActionListener(e -> {
			clientUser.myClasses();
		});
		vp.getBtnClases().addActionListener(e -> {
			clientUser.index();
		});
	}
	
	public int getRol() {return rol;}
	public void setRol(int rol) {this.rol = rol;}
	public MainView getVp() {return vp;}
	public void setVp(MainView vp) {this.vp = vp;}
	public EquipmentController getEquipments() {return equipments;}
	public TrainerController getTrainers() {return trainers;}
	public GymClassController getGymClasses() {return gymClasses;}
	public ClientsController getClients() {return clients;}
	public ClientUserController getClientUser() {return clientUser;}
	public HomeController getHome() {return home;}
	public User getLoggedUser() {return loggedUser;}

}

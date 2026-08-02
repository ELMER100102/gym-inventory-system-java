package com.proyectogym.mvc.models.vo;

public class EmergencyContact {
	private int idClient;
	private String name;
	private String phone;
	
	public EmergencyContact() {}

	public EmergencyContact(int idClient, String name, String phone) {
		this.idClient = idClient;
		this.name = name;
		this.phone = phone;
	}

	public int getIdClient() {
		return idClient;
	}

	public void setIdClient(int idClient) {
		this.idClient = idClient;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	};

}

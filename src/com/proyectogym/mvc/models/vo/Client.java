package com.proyectogym.mvc.models.vo;

import java.time.LocalDate;

public class Client {
	private int id;
	private String name;
	private String eMail;
	private LocalDate entryDate;
	private String gender;
	private String phone;
	private String idCard;
	private boolean status;
	private int idUsuario;

	public Client() {
	}

	public Client(int id, String name, String eMail, LocalDate entryDate, String gender, String phone, String idCard,
			boolean status, int idUsuario) {
		this.id = id;
		this.name = name;
		this.eMail = eMail;
		this.entryDate = entryDate;
		this.gender = gender;
		this.phone = phone;
		this.idCard = idCard;
		this.status = status;
		this.idUsuario = idUsuario;
	}

	public Client(String name, String eMail, LocalDate entryDate, String gender, String phone, String idCard,
			int idUsuario) {
		this.id = 0;
		this.name = name;
		this.eMail = eMail;
		this.entryDate = entryDate;
		this.gender = gender;
		this.phone = phone;
		this.idCard = idCard;
		this.status = true;
		this.idUsuario = idUsuario;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEMail() {
		return eMail;
	}

	public void setEMail(String eMail) {
		this.eMail = eMail;
	}

	public LocalDate getEntryDate() {
		return entryDate;
	}

	public void setEntryDate(LocalDate entryDate) {
		this.entryDate = entryDate;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getIdCard() {
		return idCard;
	}

	public void setIdCard(String idCard) {
		this.idCard = idCard;
	}

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	public int getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(int idUsuario) {
		this.idUsuario = idUsuario;
	}

}

package com.proyectogym.mvc.models.vo;

public class Certificate {
	private int id;
	private String institution;
	private String specialty;
	private int hours;
	
	public Certificate() {}
	
	public Certificate(int id, String institution, String specialty, int hours) {
		super();
		this.id = id;
		this.institution = institution;
		this.specialty = specialty;
		this.hours = hours;
	}
	public Certificate(String institution, String specialty, int hours) {
		this.id = 0;
		this.institution = institution;
		this.specialty = specialty;
		this.hours = hours;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getInstitution() {
		return institution;
	}

	public void setInstitution(String institution) {
		this.institution = institution;
	}

	public String getSpecialty() {
		return specialty;
	}

	public void setSpecialty(String specialty) {
		this.specialty = specialty;
	}

	public int getHours() {
		return hours;
	}

	public void setHours(int hours) {
		this.hours = hours;
	}
	
	
}

package com.proyectogym.mvc.models.vo;

public class Trainer {
	private int id;
	private String codTrainer;
	private String name;
	private String gender;
	private double salary;
	private String phone;
	private String photo;
	
	public Trainer() {}
	
	public Trainer(int id, String codTrainer, String name, String sex, double salary, String celphone, String photo) {
		this.id = id;
		this.codTrainer = codTrainer;
		this.name = name;
		this.gender = sex;
		this.salary = salary;
		this.phone = celphone;
		this.photo = photo;
	}
	
	public Trainer(String codTrainer, String name, String sex, double salary, String celphone, String photo) {
		this.id = 0;
		this.codTrainer = codTrainer;
		this.name = name;
		this.gender = sex;
		this.salary = salary;
		this.phone = celphone;
		this.photo = photo;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCodTrainer() {
		return codTrainer;
	}

	public void setCodTrainer(String codTrainer) {
		this.codTrainer = codTrainer;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getPhoto() {
		return photo;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
	}
	
	
}

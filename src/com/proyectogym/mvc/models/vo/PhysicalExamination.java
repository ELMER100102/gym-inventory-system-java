package com.proyectogym.mvc.models.vo;

import java.time.LocalDate;

public class PhysicalExamination {
	private int id;
	private int idClient;
	private LocalDate date;
	private double weight;
	private double height;
	private double imc;
	private String observations;
	
	public PhysicalExamination() {}

	public PhysicalExamination(int id, int idClient, LocalDate date, double weight, double height, double fatPercentage,
			String observations) {
		this.id = id;
		this.idClient = idClient;
		this.date = date;
		this.weight = weight;
		this.height = height;
		this.imc = fatPercentage;
		this.observations = observations;
	}
	
	public PhysicalExamination(int idClient, LocalDate date, double weight, double height, String observations) {
		this.id = 0;
		this.idClient = idClient;
		this.date = date;
		this.weight = weight;
		this.height = height;
		this.imc = calculateIMC();
		this.observations = observations;
	}
	
	public double calculateIMC(){
		return weight / (height * height); 
	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getIdClient() {
		return idClient;
	}

	public void setIdClient(int idClient) {
		this.idClient = idClient;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public double getHeight() {
		return height;
	}

	public void setHeight(double height) {
		this.height = height;
	}

	public String getObservations() {
		return observations;
	}

	public void setObservations(String observations) {
		this.observations = observations;
	}

	public double getImc() {
		return imc;
	}

	public void setImc(double imc) {
		this.imc = imc;
	}
	
}

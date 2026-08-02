package com.proyectogym.mvc.models.vo;

import java.time.LocalDate;

public class GymClass {
	private int id;
	private String name;
	private int capacity;
	private String trainerCod;
	private String level;
	private LocalDate date;
	private double cost;
	
	public GymClass() {}
	
	public GymClass(int id, String name, int capacity, String trainerCod, String level, LocalDate date, double cost) {
		this.id = id;
		this.name = name;
		this.capacity = capacity;
		this.trainerCod = trainerCod;
		this.level = level;
		this.date = date;
		this.cost = cost;
	}
	
	public GymClass(String name, int capacity, String trainerCod, String level, LocalDate date, double cost) {
		this.id = 0;
		this.name = name;
		this.capacity = capacity;
		this.trainerCod = trainerCod;
		this.level = level;
		this.date = date;
		this.cost = cost;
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

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	public String getTrainerCod() {
		return trainerCod;
	}

	public void setTrainerCod(String trainerCod) {
		this.trainerCod = trainerCod;
	}

	public String getLevel() {
		return level;
	}

	public void setLevel(String level) {
		this.level = level;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public double getCost() {
		return cost;
	}

	public void setCost(double cost) {
		this.cost = cost;
	}
	
}

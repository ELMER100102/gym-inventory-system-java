package com.proyectogym.mvc.models.vo;

public class Equipment {
    private int id;
    private String name;
    private String brand;
    private String status;
    private String photo;

    public Equipment() {}

    public Equipment(int id, String name, String brand, String status, String photo) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.status = status;
        this.photo = photo;
    }

    public Equipment(String name, String brand, String status, String photo) {
        this.id = 0;
        this.name = name;
        this.brand = brand;
        this.status = status;
        this.photo = photo;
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

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPhoto() {
		return photo;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
	}
    
    
}
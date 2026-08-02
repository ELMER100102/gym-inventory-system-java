package com.proyectogym.mvc.models.vo;

public class User {
	private int idUsuario;
	private String username;
	private String password;
	private int rol;

	public User() {
	}

	public User(int idUsuario, String username, String password, int rol) {
		this.idUsuario = idUsuario;
		this.username = username;
		this.password = password;
		this.rol = rol;
	}

	public User(String username, String password, int rol) {
		this.username = username;
		this.password = password;
		this.rol = rol;
	}

	public int getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(int idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public int getRol() {
		return rol;
	}

	public void setRol(int rol) {
		this.rol = rol;
	}
}

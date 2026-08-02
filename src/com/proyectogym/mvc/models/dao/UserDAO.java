package com.proyectogym.mvc.models.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

import com.proyectogym.mvc.models.vo.User;
import com.proyectogym.mvc.views.Ui;

public class UserDAO implements DAO<User> {

	@Override
	public boolean insert(User item) {
		String sql = "INSERT INTO usuario (username, password, rol) VALUES (?, ?, ?)";

		try (Connection con = Conexion.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, item.getUsername());
			ps.setString(2, item.getPassword());
			ps.setInt(3, item.getRol());
			
			return ps.executeUpdate() > 0;
		} catch (SQLIntegrityConstraintViolationException e) {
			Ui.warning("El nombre de usuario ya existe");
			return false;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean update(User item, int id) {
		return false;
	}

	@Override
	public boolean delete(int id) {
		return false;
	}

	@Override
	public User getItem(int id) {
		return null;
	}

	@Override
	public List<User> getList() {
		// TODO Auto-generated method stub
		return null;
	}

	public User validateUser(String username, String password) {
		String sql = "SELECT id_usuario, username, rol FROM usuario WHERE username = ? AND password = ?";

		try (Connection con = Conexion.getConnection(); 
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, username);
			ps.setString(2, password);

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return new User(
						rs.getInt("id_usuario"), 
						rs.getString("username"), 
						null, 
						rs.getInt("rol")
					);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
}

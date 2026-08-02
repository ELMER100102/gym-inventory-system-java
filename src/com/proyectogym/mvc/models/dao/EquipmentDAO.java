package com.proyectogym.mvc.models.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.proyectogym.mvc.models.vo.Equipment;

public class EquipmentDAO implements DAO<Equipment> {

	@Override
	public boolean insert(Equipment item) {
		String sql = "INSERT INTO equipo (nombre, marca, estado, foto) VALUES (?, ?, ?, ?)";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, item.getName());
			ps.setString(2, item.getBrand());
			ps.setString(3, item.getStatus());
			ps.setString(4, item.getPhoto());
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean update(Equipment item, int id) {
		String sql = "UPDATE equipo SET nombre=?, marca=?, estado=?, foto=? WHERE id=?";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, item.getName());
			ps.setString(2, item.getBrand());
			ps.setString(3, item.getStatus());
			ps.setString(4, item.getPhoto());
			ps.setInt(5, id);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean delete(int id) {
		String sql = "DELETE FROM equipo WHERE id=?";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public Equipment getItem(int id) {
		String sql = "SELECT * FROM equipo WHERE id=?";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next())
				return map(rs);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<Equipment> getList() {
		List<Equipment> list = new ArrayList<>();
		String sql = "SELECT * FROM equipo";
		try (Connection con = Conexion.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next())
				list.add(map(rs));
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	private Equipment map(ResultSet rs) throws SQLException {
		return new Equipment(rs.getInt("id"), rs.getString("nombre"), rs.getString("marca"), rs.getString("estado"),
				rs.getString("foto"));
	}
}

package com.proyectogym.mvc.models.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.proyectogym.mvc.models.vo.EmergencyContact;

public class EmergencyContactDAO implements DAO<EmergencyContact> {

	@Override
	public boolean insert(EmergencyContact item) {
		String sql = "INSERT INTO contacto_emergencia VALUES (?,?,?)";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, item.getIdClient());
			ps.setString(2, item.getName());
			ps.setString(3, item.getPhone());
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean update(EmergencyContact item, int idClient) {
		String sql = "UPDATE contacto_emergencia SET nombre=?, telefono=? WHERE id_cliente=?";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, item.getName());
			ps.setString(2, item.getPhone());
			ps.setInt(3, idClient);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean delete(int idClient) {
			return false;
	}

	@Override
	public EmergencyContact getItem(int idClient) {
		String sql = "SELECT * FROM contacto_emergencia WHERE id_cliente = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idClient);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return map(rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
	}

	@Override
	public List<EmergencyContact> getList() {return null;} // NO HAY LISTA , CADA CLIENTE TIENE UN CONTACTO

	public EmergencyContact map(ResultSet rs) throws SQLException {
        return new EmergencyContact(
            rs.getInt("id_cliente"),
            rs.getString("nombre"),
            rs.getString("telefono")
        );
    }
	
}

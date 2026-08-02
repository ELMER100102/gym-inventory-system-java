package com.proyectogym.mvc.models.dao;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.proyectogym.mvc.models.vo.Client;
import com.proyectogym.mvc.models.vo.PhysicalExamination;
import com.proyectogym.mvc.views.Ui;

public class ClientDAO implements DAO<Client> {

	@Override
	public boolean insert(Client item) {
		String sql = "INSERT INTO cliente (nombre, correo, fecha_inscripcion, genero, telefono, cedula, estado, id_usuario) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

		try (Connection con = Conexion.getConnection();

				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, item.getName());
			ps.setString(2, item.getEMail());
			ps.setDate(3, Date.valueOf(item.getEntryDate()));
			ps.setString(4, item.getGender());
			ps.setString(5, item.getPhone());
			ps.setString(6, item.getIdCard());
			ps.setBoolean(7, item.isStatus());
			if(item.getIdUsuario() == 0) {
			    ps.setNull(8, java.sql.Types.INTEGER);
			} else {
			    ps.setInt(8, item.getIdUsuario());
			}
			return ps.executeUpdate() > 0;
		} catch (SQLIntegrityConstraintViolationException e) {
	        Ui.warning("La cédula ya existe");
	        return false;
	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}

	@Override
	public boolean update(Client item, int id) {
		String sql = "UPDATE cliente SET nombre=?, correo=?, fecha_inscripcion=?, "
				+ "genero=?, telefono=?, cedula=?, estado=?, id_usuario=? WHERE id=?";

		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, item.getName());
			ps.setString(2, item.getEMail());
			ps.setDate(3, Date.valueOf(item.getEntryDate()));
			ps.setString(4, item.getGender());
			ps.setString(5, item.getPhone());
			ps.setString(6, item.getIdCard());
			ps.setBoolean(7, item.isStatus());
			if (item.getIdUsuario() == 0) {
				ps.setNull(8, java.sql.Types.INTEGER);
			} else {
				ps.setInt(8, item.getIdUsuario());
			}
			ps.setInt(9, id);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean delete(int id) {
		String sql = "DELETE FROM cliente WHERE id = ?";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			return ps.executeUpdate() > 0;
		} catch (SQLException E) {
			E.printStackTrace();
			return false;
		}
	}

	@Override
	public Client getItem(int id) {
		String sql = "SELECT * FROM cliente WHERE id = ?";
	    try (Connection con = Conexion.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setInt(1, id);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) return map(rs);
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return null;
	}

	public Client getByIdCard(String idCard) {
	    String sql = "SELECT * FROM cliente WHERE cedula = ?";
	    try (Connection con = Conexion.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, idCard);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) return map(rs);
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return null;
	}
	
	@Override
	public List<Client> getList() {
		List<Client> list = new ArrayList<>();

		String sql = "SELECT * FROM cliente";
		try (Connection con = Conexion.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				list.add(map(rs));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	public boolean updateStatus(int idClient, LocalDate lastPayment) {
	    boolean active = lastPayment != null && 
	                      !lastPayment.isBefore(LocalDate.now().minusDays(30));

	    String sql = "UPDATE cliente SET estado = ? WHERE id = ?";
	    try (Connection con = Conexion.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setBoolean(1, active);
	        ps.setInt(2, idClient);
	        return ps.executeUpdate() > 0;
	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}
	
	private Client map(ResultSet rs) throws SQLException {
		return new Client(rs.getInt("id"), rs.getString("nombre"), rs.getString("correo"),
				rs.getDate("fecha_inscripcion").toLocalDate(), rs.getString("genero"), rs.getString("telefono"),
				rs.getString("cedula"), rs.getBoolean("estado"), rs.getInt("id_usuario"));
	}

}

package com.proyectogym.mvc.models.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.proyectogym.mvc.models.vo.Client;
import com.proyectogym.mvc.models.vo.GymClass;
import com.proyectogym.mvc.views.Ui;

public class GymClassDAO implements DAO<GymClass> {

	@Override
	public boolean insert(GymClass item) {
		String sql = "INSERT INTO clase (nombre, capacidad, cod_entrenador, nivel, fecha, costo) "
				+ "VALUES (?, ?, ?, ?, ?, ?)";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, item.getName());
			ps.setInt(2, item.getCapacity());
			ps.setString(3, item.getTrainerCod());
			ps.setString(4, item.getLevel());
			ps.setDate(5, Date.valueOf(item.getDate()));
			ps.setDouble(6, item.getCost());
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean update(GymClass item, int id) {
		String sql = "UPDATE clase SET nombre=?, capacidad=?, cod_entrenador=?, nivel=?, fecha=?, costo=? " + "WHERE id=?";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, item.getName());
			ps.setInt(2, item.getCapacity());
			ps.setString(3, item.getTrainerCod());
			ps.setString(4, item.getLevel());
			ps.setDate(5, Date.valueOf(item.getDate()));
			ps.setDouble(6, item.getCost());
			ps.setInt(7, id);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean delete(int id) {
		String sql = "DELETE FROM clase WHERE id=?";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public GymClass getItem(int id) {
		String sql = "SELECT * FROM clase WHERE id=?";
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
	public List<GymClass> getList() {
		List<GymClass> list = new ArrayList<>();
		String sql = "SELECT * FROM clase ORDER BY fecha ASC";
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

	public boolean addClient(int idClase, int idCliente) {
		// Validar capacidad antes de inscribir
		GymClass clase = getItem(idClase);
		if (clase != null && countClients(idClase) >= clase.getCapacity()) {
			Ui.warning("La clase ya alcanzó su capacidad máxima.");
			return false;
		}

		String sql = "INSERT INTO asiste (id_clase, id_cliente) VALUES (?, ?)";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, idClase);
			ps.setInt(2, idCliente);
			return ps.executeUpdate() > 0;
		} catch (SQLIntegrityConstraintViolationException e) {
			Ui.warning("El cliente ya está inscrito en esta clase.");
			return false;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean removeClient(int idClase, int idCliente) {
		String sql = "DELETE FROM asiste WHERE id_clase=? AND id_cliente=?";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, idClase);
			ps.setInt(2, idCliente);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public List<Client> getClients(int idClase) {
	        List<Client> list = new ArrayList<>();
	        String sql = "SELECT c.* FROM cliente c JOIN asiste a ON c.id = a.id_cliente WHERE a.id_clase = ?";
	        try (Connection con = Conexion.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setInt(1, idClase);
	            ResultSet rs = ps.executeQuery();
	            while (rs.next()) {
	                list.add(new Client(
	                    rs.getInt("id"),
	                    rs.getString("nombre"),
	                    rs.getString("correo"),
	                    rs.getDate("fecha_inscripcion").toLocalDate(),
	                    rs.getString("genero"),
	                    rs.getString("telefono"),
	                    rs.getString("cedula"),
	                    rs.getBoolean("estado"),
	                    rs.getInt("id_usuario")
	                ));
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return list;
	    }
	public List<GymClass> getByClient(int idCliente) {
        List<GymClass> list = new ArrayList<>();
        String sql = "SELECT c.* FROM clase c JOIN asiste a ON c.id = a.id_clase WHERE a.id_cliente = ? ORDER BY c.fecha DESC";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
	public boolean clientExists(int idClase, int idCliente) {
        String sql = "SELECT 1 FROM asiste WHERE id_clase=? AND id_cliente=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idClase);
            ps.setInt(2, idCliente);
            return ps.executeQuery().next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
	public int countClients(int idClase) {
        String sql = "SELECT COUNT(*) FROM asiste WHERE id_clase=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idClase);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

	 private GymClass map(ResultSet rs) throws SQLException {
	        return new GymClass(
	            rs.getInt("id"),
	            rs.getString("nombre"),
	            rs.getInt("capacidad"),
	            rs.getString("cod_entrenador"),
	            rs.getString("nivel"),
	            rs.getDate("fecha").toLocalDate(),
	            rs.getDouble("costo")
	        );
	    }
}

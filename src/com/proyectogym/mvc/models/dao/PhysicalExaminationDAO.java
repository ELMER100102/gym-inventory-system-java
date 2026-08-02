package com.proyectogym.mvc.models.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.proyectogym.mvc.models.vo.PhysicalExamination;

public class PhysicalExaminationDAO implements DAO<PhysicalExamination>{

	@Override
	public boolean insert(PhysicalExamination item) {
		String sql = "INSERT INTO examen_fisico (id_cliente, fecha, peso, estatura, imc, observaciones) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
     try (Connection con = Conexion.getConnection();
          PreparedStatement ps = con.prepareStatement(sql)) {
         ps.setInt(1, item.getIdClient());
         ps.setDate(2, Date.valueOf(item.getDate()));
         ps.setDouble(3, item.getWeight());
         ps.setDouble(4, item.getHeight());
         ps.setDouble(5, item.getImc());
         ps.setString(6, item.getObservations());
         return ps.executeUpdate() > 0;
     } catch (SQLException e) {
         e.printStackTrace();
         return false;
     }
	}

	@Override
	public boolean update(PhysicalExamination item, int id) {
         return false;
	}

	@Override
	public boolean delete(int id) {
		String sql = "DELETE FROM examen_fisico WHERE id=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
	}

	@Override
	public PhysicalExamination getItem(int id) {
        return null;
	}

	@Override
	public List<PhysicalExamination> getList() {
        return null;
	}
	
	public List<PhysicalExamination> getByClient(int idCliente) {
        List<PhysicalExamination> list = new ArrayList<>();
        String sql = "SELECT * FROM examen_fisico WHERE id_cliente=? ORDER BY fecha DESC";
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

	private PhysicalExamination map(ResultSet rs) throws SQLException {
        return new PhysicalExamination(
            rs.getInt("id"),
            rs.getInt("id_cliente"),
            rs.getDate("fecha").toLocalDate(),
            rs.getDouble("peso"),
            rs.getDouble("estatura"),
            rs.getDouble("imc"),
            rs.getString("observaciones")
        );
    }
}

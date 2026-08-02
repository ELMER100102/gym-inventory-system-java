// dao/TrainerDAO.java
package com.proyectogym.mvc.models.dao;

import com.proyectogym.mvc.models.vo.Certificate;
import com.proyectogym.mvc.models.vo.Trainer;
import com.proyectogym.mvc.views.Ui;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TrainerDAO implements DAO<Trainer> {


	@Override
	public boolean insert(Trainer item) {
		String sql = "INSERT INTO entrenador (cod_entrenador, nombre, genero, salario, telefono, foto) "
				+ "VALUES (?, ?, ?, ?, ?, ?)";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, item.getCodTrainer());
			ps.setString(2, item.getName());
			ps.setString(3, item.getGender());
			ps.setDouble(4, item.getSalary());
			ps.setString(5, item.getPhone());
			ps.setString(6, item.getPhoto());
			return ps.executeUpdate() > 0;
		} catch (SQLIntegrityConstraintViolationException e) {
			Ui.warning("El código de entrenador ya existe.");
			return false;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean update(Trainer item, int id) {
		String sql = "UPDATE entrenador SET cod_entrenador=?, nombre=?, genero=?, salario=?, telefono=?, foto=? "
				+ "WHERE id=?";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, item.getCodTrainer());
			ps.setString(2, item.getName());
			ps.setString(3, item.getGender());
			ps.setDouble(4, item.getSalary());
			ps.setString(5, item.getPhone());
			ps.setString(6, item.getPhoto());
			ps.setInt(7, id);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean delete(int id) {
		String sql = "DELETE FROM entrenador WHERE id=?";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public Trainer getItem(int id) {
		String sql = "SELECT * FROM entrenador WHERE id=?";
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
	public List<Trainer> getList() {
		List<Trainer> list = new ArrayList<>();
		String sql = "SELECT * FROM entrenador";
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

	// CERTIFICADOS
	public boolean addCertificate(String codTrainer, int idCertificate) {
		String sql = "INSERT INTO posee (cod_entrenador, id_certificacion) VALUES (?, ?)";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, codTrainer);
			ps.setInt(2, idCertificate);
			return ps.executeUpdate() > 0;
		} catch (SQLIntegrityConstraintViolationException e) {
			Ui.warning("El entrenador ya tiene esa certificación.");
			return false;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean removeCertificate(String codTrainer, int idCertificate) {
		String sql = "DELETE FROM posee WHERE cod_entrenador=? AND id_certificacion=?";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, codTrainer);
			ps.setInt(2, idCertificate);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public List<Certificate> getCertificates(String codTrainer) {
		List<Certificate> list = new ArrayList<>();
		String sql = "SELECT c.* FROM certificacion c JOIN posee p ON c.id_certificacion = p.id_certificacion WHERE p.cod_entrenador = ?";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, codTrainer);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				list.add(new Certificate(rs.getInt("id_certificacion"), rs.getString("institucion"),
						rs.getString("especialidad"), rs.getInt("horas")));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	//VERIFICAR QUE EL CODIGO DEL ENTRENDAOR EXISTE
	public boolean exists(String codTrainer) {
	    String sql = "SELECT 1 FROM entrenador WHERE cod_entrenador = ?";
	    try (Connection con = Conexion.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, codTrainer);
	        return ps.executeQuery().next();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return false;
	}
	
	private Trainer map(ResultSet rs) throws SQLException {
		return new Trainer(rs.getInt("id"), rs.getString("cod_entrenador"), rs.getString("nombre"), rs.getString("genero"),
				rs.getDouble("salario"), rs.getString("telefono"), rs.getString("foto"));
	}
}
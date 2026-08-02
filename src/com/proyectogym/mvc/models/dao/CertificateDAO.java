package com.proyectogym.mvc.models.dao;

import com.proyectogym.mvc.models.vo.Certificate;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CertificateDAO implements DAO<Certificate>{

	@Override
	public boolean insert(Certificate item) {return false;}

	@Override
	public boolean update(Certificate item, int id) {return false;}

	@Override
	public boolean delete(int id) {
		 String sql = "DELETE FROM certificacion WHERE id_certificacion=?";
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
	public Certificate getItem(int id) {return null;}

	@Override
	public List<Certificate> getList() {return null;}

	public int insertAndGetId(Certificate item) {
	    String sql = "INSERT INTO certificacion (institucion, especialidad, horas) VALUES (?, ?, ?)";
	    try (Connection con = Conexion.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
	        ps.setString(1, item.getInstitution());
	        ps.setString(2, item.getSpecialty());
	        ps.setInt(3, item.getHours());
	        ps.executeUpdate();
	        ResultSet rs = ps.getGeneratedKeys();
	        if (rs.next()) return rs.getInt(1);
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return 0;
	}
	
	private Certificate map(ResultSet rs) throws SQLException {
        return new Certificate(
            rs.getInt("id_certificacion"),
            rs.getString("institucion"),
            rs.getString("especialidad"),
            rs.getInt("horas")
        );
    }
	
}

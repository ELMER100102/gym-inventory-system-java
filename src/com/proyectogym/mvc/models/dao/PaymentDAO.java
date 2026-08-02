package com.proyectogym.mvc.models.dao;

import com.proyectogym.mvc.models.vo.Payment;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.proyectogym.mvc.models.vo.Payment;

public class PaymentDAO implements DAO<Payment> {

	@Override
	public boolean insert(Payment item) {
		String sql = "INSERT INTO pago VALUES(null,?,?,?,?,?)";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, item.getIdClient());
			ps.setString(2, item.getMethod());
			ps.setDouble(3, item.getAmountDue());
			ps.setDate(4, Date.valueOf(item.getDate()));
			ps.setString(5, item.getPaymentReason());
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean update(Payment item, int id) {
			return false;
	}

	@Override
	public boolean delete(int id) {
		String sql = "DELETE FROM pago WHERE id + ?";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public Payment getItem(int id) {
		return null;
	}

	@Override
	public List<Payment> getList() {
		return null;
	}

	// Listar pagos de un cliente específico
	public List<Payment> getListByClient(int idClient) {
		List<Payment> lista = new ArrayList<>();
		String sql = "SELECT * FROM pago WHERE id_cliente = ?";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, idClient);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				lista.add(map(rs));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return lista;
	}

	// Fecha del último pago de un cliente
	public LocalDate getLastMembershipPayment(int idCliente) {
	    String sql = "SELECT MAX(fecha) FROM pago WHERE id_cliente = ? AND motivo LIKE 'Mensualidad%'";
	    try (Connection con = Conexion.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setInt(1, idCliente);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next() && rs.getDate(1) != null) {
	            return rs.getDate(1).toLocalDate();
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return null;
	}
 
	// Ganancia total general
	public double getTotalRevenue() {
		String sql = "SELECT SUM(monto) FROM pago";
		try (Connection con = Conexion.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			if (rs.next())
				return rs.getDouble(1);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return 0.0;
	}

	// Ganancia por método general
	public double getTotalRevenue(String method) {
		String sql = "SELECT SUM(monto) FROM pago WHERE metodo = ?";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, method);
			ResultSet rs = ps.executeQuery();
			if (rs.next())
				return rs.getDouble(1);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return 0.0;
	}

	// Ganancia total entre dos fechas
	public double getTotalRevenue(LocalDate from, LocalDate to) {
		String sql = "SELECT SUM(monto) FROM pago WHERE fecha BETWEEN ? AND ?";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setDate(1, Date.valueOf(from));
			ps.setDate(2, Date.valueOf(to));
			ResultSet rs = ps.executeQuery();
			if (rs.next())
				return rs.getDouble(1);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return 0.0;
	}

	public Payment map(ResultSet rs) throws SQLException {
		return new Payment(rs.getInt("id"), rs.getInt("id_cliente"), rs.getString("metodo"), rs.getDouble("monto"),
				rs.getDate("fecha").toLocalDate(), rs.getString("motivo"));
	}
}

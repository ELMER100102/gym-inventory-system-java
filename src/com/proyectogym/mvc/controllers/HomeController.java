package com.proyectogym.mvc.controllers;

import java.time.LocalDate;
import com.proyectogym.mvc.models.dao.PaymentDAO;
import com.proyectogym.mvc.views.Ui;
import com.proyectogym.mvc.views.Home.Home;

public class HomeController extends Functions{

	private Home mv;
	private MainController mc;
	private PaymentDAO dao;

	public HomeController(MainController mc) {
		this.mv = new Home();
		this.mc = mc;
		this.dao = new PaymentDAO();
		buttons();
	}

	public void init() {
		mc.getVp().setContenido(mv, "Ganancias Generales");
		chargeTotals();
	}

	public void buttons() {
		mv.getBtnClient().addActionListener(e -> {
			mc.getClients().create();
		});
		mv.getBtnTrainer().addActionListener(e -> {
			mc.getTrainers().create();
		});
		mv.getBtnClass().addActionListener(e -> {
			mc.getGymClasses().create();
		});
		mv.getBtnMachine().addActionListener(e -> {
			mc.getEquipments().create();
		});
		mv.getBtnFilter().addActionListener(e -> {
			filter();
		});
	}

	private void chargeTotals() {
		double cash = dao.getTotalRevenue("Efectivo");
		double sinpe = dao.getTotalRevenue("Sinpe");
		double card = dao.getTotalRevenue("Tarjeta");
		double total = dao.getTotalRevenue();

		mv.getLblTotalCash().setText("Total pagado en Efectivo: ₡" + String.format("%.2f", cash));
		mv.getLblTotalSinpe().setText("Total pagado en Sinpe: ₡" + String.format("%.2f", sinpe));
		mv.getLblTotalCard().setText("Total pagado con Tarjeta: ₡" + String.format("%.2f", card));
		mv.getLblTotalRevenue().setText("Ganancia Total: ₡" + String.format("%.2f", total));
	}
	
	public void filter() {
		LocalDate startDate = getDate(mv.getJclStartDate());
		LocalDate endDate = getDate(mv.getJclEndDate());
		
		if (startDate == null || endDate == null) {
            Ui.warning("Seleccione ambas fechas.");
            return;
        }
        if (startDate.isAfter(endDate)) {
            Ui.warning("La fecha de inicio no puede ser mayor a la fecha de fin.");
            return;
        }
        
        double total = dao.getTotalRevenue(startDate, endDate);
        mv.getLblTotal().setText("Total: ₡" + String.format("%.2f", total));
	}
}

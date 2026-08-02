package com.proyectogym.mvc.controllers;

import java.time.LocalDate;

import com.proyectogym.mvc.models.dao.PaymentDAO;
import com.proyectogym.mvc.models.vo.Client;
import com.proyectogym.mvc.models.vo.Payment;
import com.proyectogym.mvc.views.Ui;

public class PaymentController extends Functions{
	private PaymentDAO dao;
	private ClientsController clients;
	
	public PaymentController(ClientsController clients) {
		dao = new PaymentDAO();
		this.clients = clients;
	}
	
	public void openPayments(Client client) {
		com.proyectogym.mvc.views.clients.Payment v = new com.proyectogym.mvc.views.clients.Payment();

		v.getBtnAddpayment().addActionListener(e -> {
			String payMethod = v.getCbxPayMethod().getSelectedItem().toString();
			String amountDueStr = v.getTxtAmountDue().getText().trim();
			LocalDate date = getDate(v.getJclDate());
			String paymentReason = v.getTxtPaymentReason().getText().trim();

			if (amountDueStr.isEmpty() || date == null) {
				Ui.warning("Complete monto y fecha.");
				return;
			}

			double amountDue;
			try {
				amountDue = Double.parseDouble(amountDueStr);
			} catch (NumberFormatException ex) {
				Ui.warning("El monto debe ser un número.");
				return;
			}

			dao.insert(new Payment(client.getId(), payMethod, amountDue, date, paymentReason));
			v.getTxtAmountDue().setText("");
			v.getJclDate().setDate(null);
			chargePayments(v, client);
		});

		v.getBtnDelete().addActionListener(e -> {
			int id = getSelectedID(v.getTable());
			if (id < 0) {
				Ui.warning("Seleccione un pago.");
				return;
			}
			dao.delete(id);
			chargePayments(v, client);
		});

		v.getBtnReturn().addActionListener(e -> clients.form(client, false));

		clients.getMc().getVp().setContenido(v, "Pagos — " + client.getName());
		chargePayments(v, client);
	}

	private void chargePayments(com.proyectogym.mvc.views.clients.Payment v, Client client) {
		v.getModelo().setRowCount(0);
		v.getModelo().setColumnIdentifiers(new String[] { "ID", "METODO", "MONTO", "FECHA", "MOTIVO" });
		double total = 0;
		for (Payment p : dao.getListByClient(client.getId())) {
			v.getModelo().addRow(new Object[] { p.getId(), p.getMethod(), p.getAmountDue(), p.getDate(), p.getPaymentReason() });
			total += p.getAmountDue();
		}
		v.getLblTotalPaid().setText("Total Pagado: ₡" + String.format("%.2f", total));
	}
	
	public void updateClientStatuses() {
	    for (Client c : clients.getDao().getList()) {
	        LocalDate lastPayment = dao.getLastMembershipPayment(c.getId());
	        clients.getDao().updateStatus(c.getId(), lastPayment);
	       
	    }
	}
}

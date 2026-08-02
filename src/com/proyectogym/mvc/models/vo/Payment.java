package com.proyectogym.mvc.models.vo;

import java.time.LocalDate;

public class Payment {
	private int id;
	private int idClient;
	private String method;
	private double amountDue;
	private LocalDate date;
	private String paymentReason;
	
	public Payment() {}
	
	public Payment(int id, int idClient, String method, double amountDue, LocalDate date, String paymentReason) {
		this.id = id;
		this.idClient = idClient;
		this.method = method;
		this.amountDue = amountDue;
		this.date = date;
		this.paymentReason = paymentReason;
	}
	public Payment(int idClient, String method, double amountDue, LocalDate date, String paymentReason) {
		this.id = 0;
		this.idClient = idClient;
		this.method = method;
		this.amountDue = amountDue;
		this.date = date;
		this.paymentReason = paymentReason;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getIdClient() {
		return idClient;
	}

	public void setIdClient(int idClient) {
		this.idClient = idClient;
	}

	public String getMethod() {
		return method;
	}

	public void setMethod(String method) {
		this.method = method;
	}

	public double getAmountDue() {
		return amountDue;
	}

	public void setAmountDue(double amountDue) {
		this.amountDue = amountDue;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public String getPaymentReason() {
		return paymentReason;
	}

	public void setPaymentReason(String paymentReason) {
		this.paymentReason = paymentReason;
	}
	
	
}

package com.proyectogym.mvc.controllers;

import java.time.LocalDate;
import java.util.List;

import com.proyectogym.mvc.models.dao.ClientDAO;
import com.proyectogym.mvc.models.dao.EmergencyContactDAO;
import com.proyectogym.mvc.models.dao.PaymentDAO;
import com.proyectogym.mvc.models.dao.PhysicalExaminationDAO;
import com.proyectogym.mvc.models.dao.UserDAO;
import com.proyectogym.mvc.models.vo.Client;
import com.proyectogym.mvc.models.vo.EmergencyContact;
import com.proyectogym.mvc.models.vo.Payment;
import com.proyectogym.mvc.models.vo.PhysicalExamination;
import com.proyectogym.mvc.models.vo.User;
import com.proyectogym.mvc.views.Index;
import com.proyectogym.mvc.views.Ui;
import com.proyectogym.mvc.views.clients.Form;
import com.proyectogym.mvc.views.clients.ShowUserDialog;

public class ClientsController extends Functions implements Controller<Client> {

	private ClientDAO dao;
	private PhysicalExaminationDAO physicalExamDao;
	private PaymentController payments;
	private EmergencyContactController emergencyContact;
	private UserDialogController userDialog;
	private UserDAO userDAO;
	private MainController mc;
	private Form v;

	public ClientsController(MainController mc) {
		this.dao = new ClientDAO();
		this.physicalExamDao = new PhysicalExaminationDAO();
		this.payments = new PaymentController(this);
		this.emergencyContact = new EmergencyContactController(this);
		this.userDialog = new UserDialogController(this);
		this.userDAO = new UserDAO();
		this.mc = mc;
	}

	@Override
	public void index() {
		Index v = new Index();
		addSearch(v.gettSearch(), v.getTable(), 0, 1, 2, 3, 4, 5, 6, 7);

		v.getBtnNew().addActionListener(e -> create());

		v.getBtnUpdate().addActionListener(e -> {
			int id = getSelectedID(v.getTable());
			if (id > 0)
				edit(id);
			else
				Ui.warning("Seleccione un cliente.");
		});

		v.getBtnDelete().addActionListener(e -> {
			int id = getSelectedID(v.getTable());
			if (id > 0) {
				int confirm = javax.swing.JOptionPane.showConfirmDialog(null, "¿Desea eliminar este cliente?",
						"Confirmar", javax.swing.JOptionPane.YES_NO_OPTION);
				if (confirm == javax.swing.JOptionPane.YES_OPTION) {
					destroy(id);
					index();
				}
			} else
				Ui.warning("Seleccione un cliente.");
		});

		mc.getVp().setContenido(v, "Clientes");
		payments.updateClientStatuses();
		v.getModelo().setDataVector(getData(), getColumns());
	}

	public void form(Client item, boolean isNew) {
		v = new Form();
		if (mc.getRol() == 3) {
			v.blockForUsers();
		}
		if (!isNew) {
			v.getTxtId().setText(item.getIdCard());
			v.getTxtName().setText(item.getName());
			v.getTxtEmail().setText(item.getEMail());
			v.getTxtPhone().setText(item.getPhone());
			v.getCbxSex().setSelectedItem(item.getGender());
			v.getLblStatus().setText("Estado: " + (item.isStatus() ? "Activo" : "Inactivo"));

			if (item.getEntryDate() != null)
				v.getJclEntryDate().setDate(java.sql.Date.valueOf(item.getEntryDate()));
			chargePhysicalExams(v, item);
		}
		v.getBtnNew().addActionListener(e -> create());

		v.getBtnDelete().addActionListener(e -> {
			if (!isNew) {
				int confirm = javax.swing.JOptionPane.showConfirmDialog(null, "¿Desea eliminar este cliente?",
						"Confirmar", javax.swing.JOptionPane.YES_NO_OPTION);
				if (confirm == javax.swing.JOptionPane.YES_OPTION) {
					destroy(item.getId());
					index();
				}
			} else
				index();
		});
		v.getBtnSave().addActionListener(e -> {
			String idCard = v.getTxtId().getText().trim();
			String name = v.getTxtName().getText().trim();
			String email = v.getTxtEmail().getText().trim();
			String phone = v.getTxtPhone().getText().trim();
			String sex = v.getCbxSex().getSelectedItem().toString();
			LocalDate date = getDate(v.getJclEntryDate());

			if (idCard.isEmpty() || name.isEmpty()) {
				Ui.warning("Cédula y nombre son obligatorios.");
				return;
			}
			if (date == null) {
				Ui.warning("Seleccione una fecha de ingreso.");
				return;
			}

			if (isNew) {
				Client newClient = new Client(name, email, date, sex, phone, idCard, 0);
				store(newClient);
				Ui.success("Cliente guardado.");
			} else {
				Client updated = new Client(item.getId(), name, email, date, sex, phone, idCard,
						item.isStatus(), item.getIdUsuario());
				update(updated, item.getId());
				Ui.success("Cliente actualizado.");
			}
			index();
		});

		v.getBtnEmergencyContact().addActionListener(e -> {
			if (isNew) {
				Ui.warning("Guarde el cliente primero.");
				return;
			}
			emergencyContact.openEmergencyContact(item);
		});
		v.getBtnPayments().addActionListener(e -> {
			if (isNew) {
				Ui.warning("Guarde el cliente primero.");
				return;
			}
			payments.openPayments(item);
		});
		v.getBtnAddUser().addActionListener(e -> {
			if (isNew) {
				Ui.warning("Guarde el cliente primero.");
				return;
			}
			userDialog.openShowUserDialog(item);
		});

		v.getBtnAddPhysicaExam().addActionListener(e -> {
			if (isNew) { Ui.warning("Guarde el cliente primero."); return; }
	        addPhysicalExam(v, item);
		});

		v.getBtnDeletePhysicalExam().addActionListener(e -> {
			 if (isNew) return;
		        deletePhysicalExam(v, item);
		});

		mc.getVp().setContenido(v, isNew ? "Nuevo Cliente" : "Editar Cliente");
	}

	private void chargePhysicalExams(Form v, Client client) {
		v.getModelo().setRowCount(0);
		v.getModelo().setColumnIdentifiers(new String[] { "ID", "FECHA", "PESO", "ESTATURA", "IMC", "OBSERVACIONES" });
		for (PhysicalExamination ex : physicalExamDao.getByClient(client.getId())) {
			v.getModelo().addRow(new Object[] {
					ex.getId(), 
					ex.getDate(),
					ex.getWeight(),
					ex.getHeight(),
					String.format("%.2f", ex.calculateIMC()),
					ex.getObservations() });
		}
	}

	private void addPhysicalExam(Form v, Client client) {
		String weightStr = v.getTxtWeight().getText().trim();
		String heightStr = v.getTxtHeight().getText().trim();
		String observation = v.getTxtObservations().getText().trim();
		LocalDate date = getDate(v.getJclDateEvaluation());

		if (weightStr.isEmpty() || heightStr.isEmpty() || date == null) {
			Ui.warning("Complete peso, estatura y fecha.");
			return;
		}

		double weight, height;
		try {
			weight = Double.parseDouble(weightStr);
			height = Double.parseDouble(heightStr);
		} catch (NumberFormatException ex) {
			Ui.warning("Peso y estatura deben ser números.");
			return;
		}

		PhysicalExamination exam = new PhysicalExamination(client.getId(), date, weight, height, observation);
		if (physicalExamDao.insert(exam)) {
			v.getTxtWeight().setText("");
			v.getTxtHeight().setText("");
			v.getTxtObservations().setText("");
			v.getJclDateEvaluation().setDate(null);
			chargePhysicalExams(v, client);
		}
	}

	private void deletePhysicalExam(Form v, Client client) {
		int id = getSelectedID(v.getTable());
		if (id < 0) {
			Ui.warning("Seleccione un examen médico");
			return;
		}
		if (physicalExamDao.delete(id)) {
			chargePhysicalExams(v, client);
		}
	}

	@Override
	public void create() {
		form(new Client(), true);
	}

	@Override
	public void edit(int id) {
		form(find(id), false);
	}

	@Override
	public void show(int id) {
	}

	@Override
	public String[] getColumns() {
		return new String[] { "ID", "CEDULA", "NOMBRE", "CORREO", "TELEFONO", "ESTADO" };

	}

	@Override
	public Object[][] getData() {
		return toMatrix(all(), c -> new Object[] { c.getId(), c.getIdCard(), c.getName(), c.getEMail(), c.getPhone(),
				c.isStatus() ? "Activo" : "Inactivo" });
	}

	@Override
	public void store(Client item) {
		dao.insert(item);
	}

	@Override
	public void update(Client updated, int id) {
		dao.update(updated, id);
	}

	@Override
	public void destroy(int id) {
		dao.delete(id);
	}

	@Override
	public List<Client> all() {
		return dao.getList();
	}

	@Override
	public Client find(int id) {
		return dao.getItem(id);
	}

	public ClientDAO getDao() {
		return dao;
	}

	public MainController getMc() {
		return mc;
	}

}

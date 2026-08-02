package com.proyectogym.mvc.controllers;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

import com.proyectogym.mvc.models.dao.GymClassDAO;
import com.proyectogym.mvc.models.vo.Client;
import com.proyectogym.mvc.models.vo.GymClass;
import com.proyectogym.mvc.models.vo.Trainer;
import com.proyectogym.mvc.views.Index;
import com.proyectogym.mvc.views.Ui;
import com.proyectogym.mvc.views.classes.Form;

public class GymClassController extends Functions implements Controller<GymClass> {

	private GymClassDAO dao;
	private MainController mc;

	public GymClassController(MainController mc) {
		this.dao = new GymClassDAO();
		this.mc = mc;
	}

	@Override
	public void index() {
		Index v = new Index();
		addSearch(v.gettSearch(), v.getTable(), 1, 2, 3);

		v.getBtnNew().addActionListener(e -> create());

		v.getBtnUpdate().addActionListener(e -> {
			int id = getSelectedID(v.getTable());
			if (id > 0)
				edit(id);
			else
				Ui.warning("Seleccione una clase.");
		});

		v.getBtnDelete().addActionListener(e -> {
			int id = getSelectedID(v.getTable());
			if (id > 0) {
				int confirm = javax.swing.JOptionPane.showConfirmDialog(null, "¿Desea eliminar esta clase?",
						"Confirmar", javax.swing.JOptionPane.YES_NO_OPTION);
				if (confirm == javax.swing.JOptionPane.YES_OPTION) {
					destroy(id);
					index();
				}
			} else
				Ui.warning("Seleccione una clase.");
		});

		mc.getVp().setContenido(v, "Clases");
		v.getModelo().setDataVector(getData(), getColumns());
	}

	public void form(GymClass item, boolean isNew) {
		Form v = new Form();

		v.getTxtClassName().setText(item.getName());
		if (!isNew) {
			v.getLblNumber().setText("Clase #" + item.getId());
			v.getTxtClassName().setText(item.getName());
			v.getSpnCapacity().setValue(item.getCapacity());
			v.getCbxLevel().setSelectedItem(item.getLevel());
			v.getTxtTrainerCode().setText(item.getTrainerCod());
			v.getTxtRegistrationFee().setText(String.valueOf(item.getCost()));

			if (item.getDate() != null)
				v.getJclDate().setDate(java.sql.Date.valueOf(item.getDate()));
		}

		v.getBtnNew().addActionListener(e -> {
			create();
		});

		v.getBtnDelete().addActionListener(e -> {
			if (!isNew) {
				int confirm = javax.swing.JOptionPane.showConfirmDialog(null, "¿Desea eliminar esta clase?",
						"Confirmar", javax.swing.JOptionPane.YES_NO_OPTION);
				if (confirm == javax.swing.JOptionPane.YES_OPTION) {
					destroy(item.getId());
					index();
				}
			} else
				index();
		});

		v.getBtnSave().addActionListener(e -> {
			String name = v.getTxtClassName().getText();
			int capacity = (int) v.getSpnCapacity().getValue();
			String trainerCod = v.getTxtTrainerCode().getText();
			String level = v.getCbxLevel().getSelectedItem().toString();
			LocalDate date = getDate(v.getJclDate());
			double cost = Double.parseDouble(v.getTxtRegistrationFee().getText());

			if (name.isEmpty()) {
				Ui.warning("El nombre es obligatorio.");
				return;
			}
			if (trainerCod.isEmpty()) {
				Ui.warning("El código del entrenador es obligatorio.");
				return;
			}
			
			if (!mc.getTrainers().getTrainerDao().exists(trainerCod)) {
			    Ui.warning("El código del entrenador no existe.");
			    return;
			}
			if (date == null) {
				Ui.warning("Seleccione una fecha.");
				return;
			}
			if (capacity <= 0) {
				Ui.warning("La capacidad debe ser mayor a 0.");
				return;
			}

			GymClass gymClass = new GymClass(name, capacity, trainerCod, level, date, cost);

			if (isNew) {
				store(gymClass);
				Ui.success("Clase guardada.");
			} else {
				update(new GymClass(item.getId(), name, capacity, trainerCod, level, date, cost), item.getId());
				Ui.success("Clase actualizada.");
			}
			index();
		});

		v.getBtnAddClient().addActionListener(e -> {
			if (isNew) {
				Ui.warning("Guarde la clase primero.");
				return;
			}
			addClient(v, item.getId());
		});

		v.getBtnRemoveClient().addActionListener(e -> {
			if (isNew)
				return;
			int idClient = getSelectedID(v.getTableClasses());
			if (idClient < 0) {
				Ui.warning("Seleccione un cliente de la lista.");
				return;
			}
			if (dao.removeClient(item.getId(), idClient)) {
				chargeClients(v, item.getId());
				updateTotal(v, find(item.getId()));
			}
		});

		mc.getVp().setContenido(v, isNew ? "Nueva Clase" : "Editar Clase");

		if (!isNew) {
			chargeClients(v, item.getId());
			updateTotal(v, item);
		}
		loadAllClients(v, item.getId());
	}

	private void chargeClients(Form v, int idClass) {
		v.getModeloClasses().setRowCount(0);
		v.getModeloClasses().setColumnIdentifiers(new String[] { "ID", "CEDULA", "NOMBRE", "TELEFONO" });
		for (Client c : dao.getClients(idClass)) {
			v.getModeloClasses().addRow(new Object[] { c.getId(), c.getIdCard(), c.getName(), c.getPhone() });
		}
	}

	private void loadAllClients(Form v, int idClass) {
		v.getModeloClients().setRowCount(0);
		v.getModeloClients().setColumnIdentifiers(new String[] { "ID", "CEDULA", "NOMBRE" });
		addSearch(v.getTxtSearchClient(), v.getTableClients(), 1, 2);
		for (Client c : mc.getClients().getDao().getList()) {
			v.getModeloClients().addRow(new Object[] { c.getId(), c.getIdCard(), c.getName() });
		}
	}

	private void addClient(Form v, int idClass) {
		int idClient = getSelectedID(v.getTableClients());
		if (idClient < 0) {
			Ui.warning("Seleccione un cliente de la lista.");
			return;
		}
		if (dao.clientExists(idClass, idClient)) {
			Ui.warning("El cliente ya está inscrito.");
			return;
		}
		if (dao.addClient(idClass, idClient)) {
			chargeClients(v, idClass);
			updateTotal(v, find(idClass));
		}
	}

	private void updateTotal(Form v, GymClass idClass) {
		int registeredClients = dao.countClients(idClass.getId());
		double total = idClass.getCost() * registeredClients;
		v.getLblTotalRevenue().setText("Total Generado: ₡" + String.format("%.2f", total));
	}

	@Override
	public void create() {
		form(new GymClass(), true);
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
		return new String[] { "ID", "NOMBRE", "CAPACIDAD", "COD.ENTRENADOR", "NIVEL", "FECHA", "COSTO" };

	}

	@Override
	public Object[][] getData() {
		return toMatrix(all(), c -> new Object[] { c.getId(), c.getName(), c.getCapacity(), c.getTrainerCod(),
				c.getLevel(), c.getDate(), c.getCost() });
	}

	@Override
	public void store(GymClass item) {
		dao.insert(item);
	}

	@Override
	public void update(GymClass updated, int id) {
		dao.update(updated, id);
	}

	@Override
	public void destroy(int id) {
		dao.delete(id);
	}

	@Override
	public List<GymClass> all() {
		return dao.getList();
	}

	@Override
	public GymClass find(int id) {
		return dao.getItem(id);
	}

}

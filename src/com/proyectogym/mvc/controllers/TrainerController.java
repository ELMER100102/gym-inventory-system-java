package com.proyectogym.mvc.controllers;

import java.util.List;

import com.proyectogym.mvc.models.dao.CertificateDAO;
import com.proyectogym.mvc.models.dao.TrainerDAO;
import com.proyectogym.mvc.models.vo.Certificate;
import com.proyectogym.mvc.models.vo.Equipment;
import com.proyectogym.mvc.models.vo.Trainer;
import com.proyectogym.mvc.views.Index;
import com.proyectogym.mvc.views.Ui;
import com.proyectogym.mvc.views.Trainers.Form;

public class TrainerController extends Functions implements Controller<Trainer> {

	private TrainerDAO trainerDao;
	private CertificateDAO certificateDao;
	private MainController mc;

	public TrainerController(MainController mc) {
		this.trainerDao = new TrainerDAO();
		this.certificateDao = new CertificateDAO();
		this.mc = mc;
	}

	@Override
	public void index() {
		Index v = new Index();
		addSearch(v.gettSearch(), v.getTable(), 0, 1, 2, 3, 4, 5);

		v.getBtnNew().addActionListener(e -> create());

		v.getBtnUpdate().addActionListener(e -> {
			int id = getSelectedID(v.getTable());
			if (id > 0)
				edit(id);
			else
				Ui.warning("Seleccione un entrenador.");
		});

		v.getBtnDelete().addActionListener(e -> {
			int id = getSelectedID(v.getTable());
			if (id > 0) {
				int confirm = javax.swing.JOptionPane.showConfirmDialog(null, "¿Desea eliminar este entrenador?",
						"Confirmar", javax.swing.JOptionPane.YES_NO_OPTION);
				if (confirm == javax.swing.JOptionPane.YES_OPTION) {
					destroy(id);
					index();
				}
			} else
				Ui.warning("Seleccione un entrenador.");
		});
		mc.getVp().setContenido(v, "Entrenadores");
		v.getModelo().setDataVector(getData(), getColumns());
	}

	public void form(Trainer item, boolean isNew) {
		Form v = new Form();

		if (!isNew) {
			v.getTxtCode().setText(item.getCodTrainer());
			v.getTxtName().setText(item.getName());
			v.getCbxSex().setSelectedItem(item.getGender());
			v.getTxtSalary().setText(item.getSalary() + "");
			v.getTxtPhone().setText(item.getPhone());

			if (!isNew && item.getPhoto() != null && !item.getPhoto().isEmpty())
				loadPhotoPreview(item.getPhoto(), v.getLblPhoto());
			chargeCertificate(v, item.getCodTrainer());
		}

		v.getBtnAddPhoto().addActionListener(e -> openPhotoChooser(v.getLblPhoto()));

		v.getBtnNew().addActionListener(e -> {
			create();
		});

		v.getBtnDelete().addActionListener(e -> {
			if (!isNew) {
				int confirm = javax.swing.JOptionPane.showConfirmDialog(null, "¿Desea eliminar este entrenador?",
						"Confirmar", javax.swing.JOptionPane.YES_NO_OPTION);
				if (confirm == javax.swing.JOptionPane.YES_OPTION) {
					destroy(item.getId());
					index();
				}
			} else
				index();
		});

		v.getBtnSave().addActionListener(e -> {
			String codTrainer = v.getTxtCode().getText().trim();
			String name = v.getTxtName().getText().trim();
			String gender = v.getCbxSex().getSelectedItem().toString();
			double salary = Double.parseDouble(v.getTxtSalary().getText());
			String phone = v.getTxtPhone().getText().trim();
			try {
				if (salary <= 0) {
					Ui.warning("El salario debe ser mayor a 0.");
					return;
				}
			} catch (NumberFormatException ex) {
				Ui.warning("El salario debe ser un número.");
				return;
			}
			if (codTrainer.isEmpty()) {
				Ui.warning("El codigo es obligatorio");
				return;
			}
			if (!isValidPhone(phone)) {
				Ui.error("El Numero de Telefono no es Valido");
				return;
			}
			String photo = "";
			if (hasPendingPhoto()) {
				String entityId = isNew ? codTrainer : String.valueOf(item.getId());
				photo = savePhoto(entityId, "trainer");
			} else if (!isNew) {
				photo = item.getPhoto();
			}

			Trainer trainer = new Trainer(codTrainer, name, gender, salary, phone, photo);

			if (isNew) {
				store(trainer);
				Ui.success("Entrenador guardado.");
			} else {
				update(new Trainer(item.getId(), codTrainer, name, gender, salary, phone, photo), item.getId());
				Ui.success("Entrenador actualizado.");
			}
			index();
		});

		v.getBtnDeleteCertificate().addActionListener(e -> {
			if (isNew) {
				Ui.warning("Guarde el entrenador primero.");
				return;
			}
			eliminateCertificate(v, item.getCodTrainer());
		});
		v.getBtnAddCertificate().addActionListener(e -> {
			if (isNew)
				return;
			addCertificate(v, item.getCodTrainer());
		});
		mc.getVp().setContenido(v, isNew ? "Nuevo Entrenador" : "Editar Entrenador");
	}

	private void chargeCertificate(Form v, String codTrainer) {
		v.getModelo().setRowCount(0);
		v.getModelo().setColumnIdentifiers(new String[] { "ID", "INSTITUCION", "ESPECIALIDAD", "HORAS" });
		for (Certificate c : trainerDao.getCertificates(codTrainer)) {
			v.getModelo().addRow(new Object[] {
				c.getId(), c.getInstitution(), c.getSpecialty(), c.getHours() });
		}
	}

	private void addCertificate(Form v, String codTrainer) {
		String institution = v.getTxtInstitution().getText().trim();
		String specialty = v.getTxtSpecialty().getText().trim();
		int hours = (int) v.getSpinner().getValue();

		if (institution.isEmpty() || specialty.isEmpty()) {
			Ui.warning("Complete institución y especialidad.");
			return;
		}
		if (hours <= 0) {
			Ui.warning("Las horas deben ser mayor a 0.");
			return;
		}

		Certificate cert = new Certificate(institution, specialty, hours);
		int idGenerated = certificateDao.insertAndGetId(cert);
		if (idGenerated == 0)
			return;

		if (trainerDao.addCertificate(codTrainer, idGenerated)) {
			v.getTxtInstitution().setText("");
            v.getTxtSpecialty()  .setText("");
            v.getSpinner()       .setValue(0);
			chargeCertificate(v, codTrainer);
		}
	}

	private void eliminateCertificate(Form v, String codEntrenador) {
		int id = getSelectedID(v.getTable());
		if (id < 0) {
			Ui.warning("Seleccione un certificado.");
			return;
		}
		if (trainerDao.removeCertificate(codEntrenador, id)) {
			certificateDao.delete(id);
			chargeCertificate(v, codEntrenador);
		}
	}

	@Override
	public void create() {
		form(new Trainer(), true);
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
		return new String[] {"ID", "CÓDIGO", "NOMBRE", "GÉNERO", "SALARIO", "TELÉFONO"};
	}

	@Override
	public Object[][] getData() {
		return toMatrix(all(), t -> new Object[] { t.getId(), t.getCodTrainer(), t.getName(), t.getGender(),
				t.getSalary(), t.getPhone() });

	}

	@Override
	public void store(Trainer item) {
		trainerDao.insert(item);
	}

	@Override
	public void update(Trainer updated, int id) {
		trainerDao.update(updated, id);
	}

	@Override
	public void destroy(int id) {
		trainerDao.delete(id);
	}

	@Override
	public List<Trainer> all() {
		return trainerDao.getList();
	}

	@Override
	public Trainer find(int id) {
		return trainerDao.getItem(id);
	}

	public TrainerDAO getTrainerDao() {
		return trainerDao;
	}
	
}

package com.proyectogym.mvc.controllers;

import java.util.List;

import com.proyectogym.mvc.models.dao.EquipmentDAO;
import com.proyectogym.mvc.models.vo.Equipment;
import com.proyectogym.mvc.views.Index;
import com.proyectogym.mvc.views.Ui;
import com.proyectogym.mvc.views.equipment.Form;

public class EquipmentController extends Functions implements Controller<Equipment> {

	private EquipmentDAO dao;
	private MainController mc;

	public EquipmentController(MainController mc) {
		this.dao = new EquipmentDAO();
		this.mc = mc;
	}

	@Override
	public void index() {
		Index v = new Index();
		addSearch(v.gettSearch(), v.getTable(), 0, 1, 2, 3);

		v.getBtnNew().addActionListener(e -> create());

		v.getBtnUpdate().addActionListener(e -> {
			int id = getSelectedID(v.getTable());
			if (id > 0)
				edit(id);
			else
				Ui.warning("Seleccione un equipo.");
		});

		v.getBtnDelete().addActionListener(e -> {
			int id = getSelectedID(v.getTable());
			if (id > 0) {
				int confirm = javax.swing.JOptionPane.showConfirmDialog(null, "¿Desea eliminar este equipo?",
						"Confirmar", javax.swing.JOptionPane.YES_NO_OPTION);
				if (confirm == javax.swing.JOptionPane.YES_OPTION) {
					destroy(id);
					index();
				}
			} else
				Ui.warning("Seleccione un equipo.");
		});
		mc.getVp().setContenido(v, "Equipos");
		v.getModelo().setDataVector(getData(), getColumns());
	}

	private void form(Equipment item, boolean isNew) {
		Form v = new Form();
		v.getLblNumber().setText("Máquina #" + (isNew ? "Nueva" : item.getId()));
		v.getTxtMachineName().setText(isNew ? "" : item.getName());
		v.getTxtBrand().setText(isNew ? "" : item.getBrand());
		v.getComboBox().setSelectedItem(isNew ? "Buen estado" : item.getStatus());

		if (!isNew && item.getPhoto() != null && !item.getPhoto().isEmpty())
			loadPhotoPreview(item.getPhoto(), v.getLblPhoto());

		v.getBtnAddPhoto().addActionListener(e -> openPhotoChooser(v.getLblPhoto()));

		v.getBtnNew().addActionListener(e -> create());

		v.getBtnDelete().addActionListener(e -> {
			if (!isNew) {
				int confirm = javax.swing.JOptionPane.showConfirmDialog(null, "¿Desea eliminar este equipo?",
						"Confirmar", javax.swing.JOptionPane.YES_NO_OPTION);
				if (confirm == javax.swing.JOptionPane.YES_OPTION) {
					destroy(item.getId());
					index();
				}
			} else
				index();
		});

		v.getBtnSave().addActionListener(e -> {
			String name = v.getTxtMachineName().getText().trim();
			String brand = v.getTxtBrand().getText().trim();
			String status = (String) v.getComboBox().getSelectedItem();

			if (name.isEmpty()) {
				Ui.warning("El nombre es obligatorio.");
				return;
			}

			String photo = "";
			if (hasPendingPhoto()) {
				String entityId = isNew ? name : String.valueOf(item.getId());
				photo = savePhoto(entityId, "equipment");
			} else if (!isNew) {
				photo = item.getPhoto();
			}

			Equipment equipment = new Equipment(name, brand, status, photo);

			if (isNew) {
				store(equipment);
				Ui.success("Equipo guardado.");
			} else {
				update(new Equipment(item.getId(), name, brand, status, photo), item.getId());
				Ui.success("Equipo actualizado.");
			}
			index();
		});
		mc.getVp().setContenido(v, isNew ? "Nuevo Equipo" : "Editar Equipo");
	}

	@Override
	public void create() {
		form(new Equipment(), true);
	}

	@Override
	public void edit(int id) {
		form(find(id), false);

	}

	@Override
	public void show(int id) {}

	@Override
	public String[] getColumns() {
		return new String[] { "ID", "NOMBRE", "MARCA", "ESTADO" };
	}

	@Override
	public Object[][] getData() {
		return toMatrix(all(), r -> new Object[] { r.getId(), r.getName(), r.getBrand(), r.getStatus() });
	}

	@Override
	public void store(Equipment item) {
		dao.insert(item);
	}

	@Override
	public void update(Equipment updated, int id) {
		dao.update(updated, id);
	}

	@Override
	public void destroy(int id) {
		dao.delete(id);
	}

	@Override
	public List<Equipment> all() {
		return dao.getList();
	}

	@Override
	public Equipment find(int id) {
		return dao.getItem(id);
	}

}

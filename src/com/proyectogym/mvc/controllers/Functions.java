package com.proyectogym.mvc.controllers;

import com.proyectogym.itil.PhotoManager;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.File;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Collection;
import java.util.function.Function;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

public class Functions {

	private File pendingPhotoFile;

	// ----- FOTO ------------------------------------------------

	// Abrir selector y mostrar preview
	public void openPhotoChooser(JLabel lblPreview) {
		JFileChooser chooser = new JFileChooser();
		chooser.setFileFilter(new FileNameExtensionFilter("Imágenes (PNG, JPG, JPEG)", "png", "jpg", "jpeg"));

		if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
			pendingPhotoFile = chooser.getSelectedFile();
			loadPhotoPreview(pendingPhotoFile.getAbsolutePath(), lblPreview);
		}
	}

	// Guardar foto y retornar ruta para la BD
	public String savePhoto(String entityId, String type) {
		if (pendingPhotoFile == null)
			return "";
		String path = PhotoManager.copyPhoto(pendingPhotoFile, entityId, type);
		pendingPhotoFile = null;
		return path;
	}

	// Cargar foto desde ruta de BD y mostrar en JLabel
	public void loadPhotoPreview(String path, JLabel lblPreview) {
		ImageIcon icon = PhotoManager.scalePhoto(path, lblPreview.getWidth(), lblPreview.getHeight());
		lblPreview.setIcon(icon != null ? icon : null);
	}

	// Limpiar foto del JLabel
	public void clearPhoto(JLabel lblPreview) {
		lblPreview.setIcon(null);
		pendingPhotoFile = null;
	}

	// Verificar si hay foto pendiente
	public boolean hasPendingPhoto() {
		return pendingPhotoFile != null;
	}
	// ----TABLA----------------------------------------------

	// CREAR UNA MATRIZ A PARTIR DE CUALQUIER COLLECTION (ArrayList / Stack / Queue)
	public static <T> Object[][] toMatrix(Collection<T> collection, Function<T, Object[]> mapper) {

		Object[][] data = new Object[collection.size()][];

		int i = 0;

		for (T item : collection) {
			data[i] = mapper.apply(item);
			i++;
		}

		return data;
	}

	// AGREGAR FUNCIONALIDAD DE BÚSQUEDA A VISTA INDEX
	public void addSearch(JTextField input, JTable tabla, int... cols) {
		input.addKeyListener(new KeyListener() {

			@Override
			public void keyTyped(KeyEvent e) {
			}

			@Override
			public void keyReleased(KeyEvent e) {
				String buscar = input.getText().trim();
				buscar(tabla, buscar, cols);
			}

			@Override
			public void keyPressed(KeyEvent e) {
			}
		});
	}

	// CASTEAR DE DATE A LOCALDATE
	public LocalDate getDate(com.toedter.calendar.JDateChooser d) {
		if (d.getDate() == null)
			return null;
		return d.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
	}

	public void buscar(JTable tabla, String buscar, int... cols) {

		TableRowSorter<TableModel> sorter = new TableRowSorter<>(tabla.getModel());
		tabla.setRowSorter(sorter);
		sorter.setRowFilter(RowFilter.regexFilter("(?i)" + buscar, cols));
		// (?i) = case-insensitive

	}

	// VALIDA LOS NUMEROS DE TELEFONO
	public boolean isValidPhone(String phone) {
		return phone.matches("\\d{8}");
	}

	public int getSelectedID(JTable tabla) {

		int row = tabla.getSelectedRow();
		if (row >= 0) {
			return (int) tabla.getValueAt(row, 0);
		} else {
			return -1;
		}

	}
}

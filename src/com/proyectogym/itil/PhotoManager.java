package com.proyectogym.itil;

import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import javax.swing.ImageIcon;

public class PhotoManager {

    private static final String TRAINER_DIR = "photos/trainers";
    private static final String EQUIPMENT_DIR = "photos/equipment";

    // Crear carpetas si no existen
    public static void ensureDirectories() {
        new File(TRAINER_DIR).mkdirs();
        new File(EQUIPMENT_DIR).mkdirs();
    }

    // Copiar foto y retornar la ruta para guardar en BD
    public static String copyPhoto(File source, String entityId, String type) {
        ensureDirectories();
        String dir = type.equals("trainer") ? TRAINER_DIR : EQUIPMENT_DIR;
        String ext = getExtension(source.getName());
        String filename = type + "_" + entityId + "_" + System.currentTimeMillis() + ext;
        File dest = new File(dir + File.separator + filename);
        try {
            Files.copy(source.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
            return dir + File.separator + filename; // ruta completa para la BD
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
    }

    // Cargar foto desde la ruta guardada en BD
    public static Image loadPhoto(String path) {
        if (path == null || path.isEmpty()) return null;
        File f = new File(path);
        if (!f.exists()) return null;
        return new ImageIcon(f.getAbsolutePath()).getImage();
    }

    // Escalar imagen para mostrar en JLabel
    public static ImageIcon scalePhoto(String path, int width, int height) {
        Image img = loadPhoto(path);
        if (img == null) return null;
        return new ImageIcon(img.getScaledInstance(width, height, Image.SCALE_SMOOTH));
    }

    private static String getExtension(String filename) {
        int idx = filename.lastIndexOf('.');
        return (idx > 0) ? filename.substring(idx).toLowerCase() : ".jpg";
    }
}
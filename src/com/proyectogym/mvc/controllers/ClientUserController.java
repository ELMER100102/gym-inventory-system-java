package com.proyectogym.mvc.controllers;

import com.proyectogym.mvc.models.dao.ClientDAO;
import com.proyectogym.mvc.models.dao.GymClassDAO;
import com.proyectogym.mvc.models.vo.Client;
import com.proyectogym.mvc.models.vo.GymClass;
import com.proyectogym.mvc.views.Ui;
import com.proyectogym.mvc.views.clients.classesForm.Form;
import com.proyectogym.mvc.views.clients.classesForm.Index;

public class ClientUserController extends Functions {

	private GymClassDAO gymClassDao;
	private ClientDAO clientDao;
	private MainController mc;
	private Client currentClient;

	public ClientUserController(MainController mc, String idCard) {
		this.gymClassDao = new GymClassDAO();
		this.clientDao = new ClientDAO();
		this.mc = mc;
		this.currentClient = clientDao.getByIdCard(idCard);
	}

	public void index() {
		Index v = new Index();
		addSearch(v.getTxtSearch(), v.getTable(), 1, 2);

		v.getBtnRegister().addActionListener(e -> {
			int id = getSelectedID(v.getTable());
			if (id > 0)
				register(id);
			else
				Ui.warning("Seleccione una clase.");
		});

		mc.getVp().setContenido(v, "Clases Disponibles");
		chargeAvailableClasses(v);
	}

	private void chargeAvailableClasses(Index v) {
		v.getModelo().setRowCount(0);
		v.getModelo().setColumnIdentifiers(
				new String[] { "ID", "NOMBRE", "NIVEL", "ENTRENADOR", "FECHA", "COSTO", "CUPOS" });
		for (GymClass c : gymClassDao.getList()) {
			int registeredClients = gymClassDao.countClients(c.getId());
			int spaces = c.getCapacity() - registeredClients;
			if (spaces > 0) {
				v.getModelo().addRow(new Object[] { c.getId(), c.getName(), c.getLevel(), c.getTrainerCod(),
						c.getDate(), c.getCost(), spaces });
			}
		}
	}
	
	private void register(int idClass) {
        if (currentClient == null) {
            Ui.error("No se encontró el perfil del cliente.");
            return;
        }
        if (gymClassDao.clientExists(idClass, currentClient.getId())) {
            Ui.warning("Ya está inscrito en esta clase.");
            return;
        }
        if (gymClassDao.addClient(idClass, currentClient.getId())) {
            Ui.success("Inscripción exitosa.");
            myClasses();
        }
    }
	
	public void myClasses() {
        Form v = new Form();

        chargeClasses(v);

        v.getBtnWithdraw().addActionListener(e -> {
            int idClass = getSelectedID(v.getTableClasses());
            if (idClass < 0) { Ui.warning("Seleccione una clase."); return; }
            int confirm = javax.swing.JOptionPane.showConfirmDialog(null,
                "¿Desea retirarse de esta clase?", "Confirmar",
                javax.swing.JOptionPane.YES_NO_OPTION);
            if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            	gymClassDao.removeClient(idClass, currentClient.getId());
                Ui.success("Se retiró de la clase.");
                chargeClasses(v);
            }
        });
        
        v.getBtnSeeProfile().addActionListener(e ->{		
			ClientsController clients = new ClientsController(mc);
			clients.form(currentClient, false);
		});

        mc.getVp().setContenido(v, "Mis Clases");
        chargeClasses(v);
    }
	private void chargeClasses(Form v) {
        v.getModeloClasses().setRowCount(0);
        v.getModeloClasses().setColumnIdentifiers(
            new String[]{"ID", "NOMBRE", "NIVEL", "ENTRENADOR", "FECHA", "COSTO"}
        );
        for (GymClass c : gymClassDao.getByClient(currentClient.getId())) {
            v.getModeloClasses().addRow(new Object[]{
                c.getId(), c.getName(), c.getLevel(),
                c.getTrainerCod(), c.getDate(), c.getCost()
            });
        }
    }
}

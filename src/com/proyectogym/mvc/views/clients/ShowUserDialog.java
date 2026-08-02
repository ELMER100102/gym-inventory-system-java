package com.proyectogym.mvc.views.clients;

import java.awt.Font;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class ShowUserDialog extends JDialog {

    private JPanel        contentPane;
    private JTextField    txtUser;
    private JPasswordField txtPass;
    private JPasswordField txtConfirm;
    private JButton       btnSave;

    public ShowUserDialog(JFrame parent) {
        super(parent, "Agregar Usuario", true);
        setResizable(false);
        setBounds(100, 100, 350, 420);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblTitle = new JLabel("CREAR USUARIO");
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 22));
        lblTitle.setForeground(new Color(255, 215, 0));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setBounds(10, 30, 314, 30);
        contentPane.add(lblTitle);

        JLabel lblUser = new JLabel("Cedula:");
        lblUser.setForeground(new Color(255, 215, 0));
        lblUser.setBounds(40, 100, 250, 20);
        contentPane.add(lblUser);

        txtUser = new JTextField();
        txtUser.setForeground(new Color(255, 215, 0));
        txtUser.setBounds(40, 125, 250, 35);
        contentPane.add(txtUser);

        JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setForeground(new Color(255, 215, 0));
        lblPass.setBounds(40, 175, 250, 20);
        contentPane.add(lblPass);

        txtPass = new JPasswordField();
        txtPass.setForeground(new Color(255, 215, 0));
        txtPass.setBounds(40, 200, 250, 35);
        contentPane.add(txtPass);

        JLabel lblConfirmar = new JLabel("Confirmar Contraseña:");
        lblConfirmar.setForeground(new Color(255, 215, 0));
        lblConfirmar.setBounds(40, 250, 250, 20);
        contentPane.add(lblConfirmar);

        txtConfirm = new JPasswordField();
        txtConfirm.setForeground(new Color(255, 215, 0));
        txtConfirm.setBounds(40, 275, 250, 35);
        contentPane.add(txtConfirm);

        btnSave = new JButton("Guardar");
        btnSave.setForeground(new Color(255, 215, 0));
        btnSave.setBounds(40, 330, 250, 40);
        contentPane.add(btnSave);

        setLocationRelativeTo(parent);
    }

    public JTextField getTxtUser(){ return txtUser; }
    public JPasswordField getTxtPass(){ return txtPass; }
    public JPasswordField getTxtConfirm(){ return txtConfirm; }
    public JButton getBtnSave(){ return btnSave; }
}
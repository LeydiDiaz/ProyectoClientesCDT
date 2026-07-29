package view;

import dao.CDTDAO;
import model.CDT;

import javax.swing.*;
import java.awt.*;

public class FormCDT extends JFrame {

    private JTextField txtNumeroCDT;
    private JTextField txtCedula;

    private JButton btnGuardar;

    public FormCDT() {

        setTitle("Registro CDT");

        setSize(350,200);

        setLocationRelativeTo(null);

        setLayout(new GridLayout(3,2));

        add(new JLabel("Numero CDT"));

        txtNumeroCDT = new JTextField();

        add(txtNumeroCDT);

        add(new JLabel("Cedula Cliente"));

        txtCedula = new JTextField();

        add(txtCedula);

        btnGuardar = new JButton("Guardar");

        add(btnGuardar);

        btnGuardar.addActionListener(e -> guardar());
    }

    private void guardar() {

        try {

            CDT cdt = new CDT(
                    Integer.parseInt(txtNumeroCDT.getText()),
                    Integer.parseInt(txtCedula.getText())
            );

            CDTDAO dao = new CDTDAO();

            boolean resultado = dao.guardar(cdt);

            JOptionPane.showMessageDialog(
                    this,
                    resultado ? "CDT guardado" : "Error al guardar"
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage()
            );
        }
    }
}

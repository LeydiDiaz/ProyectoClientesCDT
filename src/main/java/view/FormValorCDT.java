package view;

import dao.ValorCDTDAO;
import model.ValorCDT;

import javax.swing.*;
import java.awt.*;

public class FormValorCDT extends JFrame {

    private JTextField txtNumeroCDT;
    private JTextField txtValor;

    private JButton btnGuardar;

    public FormValorCDT() {

        setTitle("Registro Valor CDT");

        setSize(350,200);

        setLocationRelativeTo(null);

        setLayout(new GridLayout(3,2));

        add(new JLabel("Numero CDT"));

        txtNumeroCDT = new JTextField();

        add(txtNumeroCDT);

        add(new JLabel("Valor CDT"));

        txtValor = new JTextField();

        add(txtValor);

        btnGuardar = new JButton("Guardar");

        add(btnGuardar);

        btnGuardar.addActionListener(e -> guardar());
    }

    private void guardar() {

        try {

            ValorCDT valor = new ValorCDT(
                    Integer.parseInt(txtNumeroCDT.getText()),
                    Long.parseLong(txtValor.getText())
            );

            ValorCDTDAO dao = new ValorCDTDAO();

            boolean resultado = dao.guardar(valor);

            JOptionPane.showMessageDialog(
                    this,
                    resultado ? "Valor guardado" : "Error al guardar"
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage()
            );
        }
    }
}
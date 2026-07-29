package view;

import javax.swing.*;
import java.awt.*;

public class Menu extends JFrame {

    public Menu() {

        setTitle("Sistema CDT");

        setSize(400,300);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new GridLayout(4,1,10,10));

        JButton btnCliente =
                new JButton("Clientes");

        JButton btnCDT =
                new JButton("CDT");

        JButton btnValor =
                new JButton("Valor CDT");

        JButton btnConsulta =
                new JButton("Consultar");

        add(btnCliente);
        add(btnCDT);
        add(btnValor);
        add(btnConsulta);

        btnCliente.addActionListener(
                e -> new FormCliente().setVisible(true));

        btnCDT.addActionListener(
                e -> new FormCDT().setVisible(true));

        btnValor.addActionListener(
                e -> new FormValorCDT().setVisible(true));

        btnConsulta.addActionListener(
                e -> new Consulta().setVisible(true));
    }
}
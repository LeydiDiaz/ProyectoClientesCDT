package view;

import dao.ClienteDAO;
import model.Cliente;

import javax.swing.*;
import java.awt.*;

public class FormCliente extends JFrame {

    private JTextField txtCedula;
    private JTextField txtNombre;
    private JTextField txtTelefono;
    private JTextField txtCorreo;

    private JButton btnGuardar;

    public FormCliente() {

        setTitle("Registro Cliente");

        setSize(400,300);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new GridLayout(5,2));

        add(new JLabel("Cedula"));

        txtCedula = new JTextField();

        add(txtCedula);

        add(new JLabel("Nombre"));

        txtNombre = new JTextField();

        add(txtNombre);

        add(new JLabel("Telefono"));

        txtTelefono = new JTextField();

        add(txtTelefono);

        add(new JLabel("Correo"));

        txtCorreo = new JTextField();

        add(txtCorreo);

        btnGuardar = new JButton("Guardar");

        add(btnGuardar);

        btnGuardar.addActionListener(e -> guardar());

    }

    private void guardar() {

        try {

            Cliente cliente =
                    new Cliente(
                            Integer.parseInt(txtCedula.getText()),
                            txtNombre.getText(),
                            Long.parseLong(txtTelefono.getText()),
                            txtCorreo.getText()
                    );

            ClienteDAO dao =
                    new ClienteDAO();

            boolean resultado =
                    dao.guardar(cliente);

            if(resultado){

                JOptionPane.showMessageDialog(
                        this,
                        "Cliente guardado"
                );

            }else{

                JOptionPane.showMessageDialog(
                        this,
                        "Error al guardar"
                );
            }

        } catch (Exception ex){

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage()
            );
        }
    }
}
package view;

import dao.ConsultaDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.ResultSet;

public class Consulta extends JFrame {

    private JTextField txtCedula;
    private JLabel lblNombre;
    private JLabel lblTelefono;
    private JLabel lblCorreo;

    private JTable tabla;

    public Consulta() {

        setTitle("Consulta Cliente");

        setSize(700,500);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        JPanel superior = new JPanel();

        superior.add(new JLabel("Cedula"));

        txtCedula = new JTextField(15);

        superior.add(txtCedula);

        JButton btnBuscar =
                new JButton("Buscar");

        superior.add(btnBuscar);

        add(superior, BorderLayout.NORTH);

        JPanel datos = new JPanel(new GridLayout(3,1));

        lblNombre = new JLabel("Nombre:");

        lblTelefono = new JLabel("Telefono:");

        lblCorreo = new JLabel("Correo:");

        datos.add(lblNombre);
        datos.add(lblTelefono);
        datos.add(lblCorreo);

        add(datos, BorderLayout.WEST);

        tabla = new JTable();

        add(new JScrollPane(tabla),
                BorderLayout.CENTER);

        btnBuscar.addActionListener(e -> buscar());
    }

    private void buscar() {

        try {

            ConsultaDAO dao =
                    new ConsultaDAO();

            ResultSet rs =
                    dao.consultarPorCedula(
                            Integer.parseInt(
                                    txtCedula.getText()
                            )
                    );

            DefaultTableModel modelo =
                    new DefaultTableModel();

            modelo.addColumn("CDT");
            modelo.addColumn("Valor");

            boolean primeraFila = true;

            while (rs.next()) {

                if (primeraFila) {

                    lblNombre.setText(
                            "Nombre: " +
                                    rs.getString("nombre"));

                    lblTelefono.setText(
                            "Telefono: " +
                                    rs.getString("telefono"));

                    lblCorreo.setText(
                            "Correo: " +
                                    rs.getString("correo"));

                    primeraFila = false;
                }

                modelo.addRow(
                        new Object[]{
                                rs.getInt("numero_cdt"),
                                rs.getLong("valor_cdt")
                        }
                );
            }

            tabla.setModel(modelo);

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage()
            );
        }
    }
}
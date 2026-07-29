package dao;

import model.Cliente;
import util.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ClienteDAO {
    public boolean guardar(Cliente cliente) {

        try {

            String sql =
                    "INSERT INTO CLIENTE " +
                            "(cedula,nombre,telefono,correo) " +
                            "VALUES (?,?,?,?)";

            Connection conn = Conexion.conectar();

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, cliente.getCedula());
            ps.setString(2, cliente.getNombre());
            ps.setLong(3, cliente.getTelefono());
            ps.setString(4, cliente.getCorreo());

            ps.executeUpdate();

            conn.close();

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
}

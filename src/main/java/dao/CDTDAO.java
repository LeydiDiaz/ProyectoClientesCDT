package dao;

import model.CDT;
import util.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class CDTDAO {
    public boolean guardar(CDT cdt) {

        try {

            String sql =
                    "INSERT INTO CDT " +
                            "(numero_cdt,cedula) " +
                            "VALUES (?,?)";

            Connection conn =
                    Conexion.conectar();

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, cdt.getNumeroCDT());
            ps.setInt(2, cdt.getCedula());

            ps.executeUpdate();

            conn.close();

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
}

package dao;

import model.ValorCDT;
import util.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ValorCDTDAO {
    public boolean guardar(ValorCDT valor) {

        try {

            String sql =
                    "INSERT INTO VALOR_CDT " +
                            "(numero_cdt,valor_cdt) " +
                            "VALUES (?,?)";

            Connection conn =
                    Conexion.conectar();

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, valor.getNumeroCDT());
            ps.setLong(2, valor.getValorCDT());

            ps.executeUpdate();

            conn.close();

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
}

package dao;

import util.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ConsultaDAO {

    public ResultSet consultarPorCedula(int cedula) throws Exception {

        Connection conn = Conexion.conectar();

        String sql =
                """
                SELECT
                    c.nombre,
                    c.telefono,
                    c.correo,
                    d.numero_cdt,
                    v.valor_cdt
                FROM CLIENTE c
                INNER JOIN CDT d
                    ON c.cedula = d.cedula
                INNER JOIN VALOR_CDT v
                    ON d.numero_cdt = v.numero_cdt
                WHERE c.cedula = ?
                """;

        PreparedStatement ps =
                conn.prepareStatement(sql);

        ps.setInt(1, cedula);

        return ps.executeQuery();
    }
}
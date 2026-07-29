package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    private static final String URL =
            "jdbc:mysql://localhost:3306/BD_CLIENTES_CDT";

    private static final String USER = "root";

    private static final String PASSWORD = "$MHdev26$";

    public static Connection conectar() throws Exception {

        return DriverManager.getConnection(
                URL,
                USER,
                PASSWORD
        );

    }
}
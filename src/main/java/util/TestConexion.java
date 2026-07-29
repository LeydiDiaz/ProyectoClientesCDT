package util;

public class TestConexion {
    public static void main(String[] args) {

        try {

            Conexion.conectar();

            System.out.println("Conexión exitosa a SQL Server");

        } catch (Exception e) {

            System.out.println("Error de conexión");
            e.printStackTrace();
        }
    }
}

package stockmanager;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/stockmanager";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "Michelusnich3043";

    public static Connection getConexion() {
        try {
            Connection conn = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            System.out.println("✔ Conexion exitosa a MySQL");
            return conn;
        } catch (Exception e) {
            System.out.println("✘ Error de conexion: " + e.getMessage());
            return null;
        }
    }
}

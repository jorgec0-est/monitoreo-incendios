package cl.gestionemergencia.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/gestion_emergencias";

    private static final String USER = "root";
    private static final String PASSWORD = "1234";
    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {
        try {
            Connection conexion = conectar();
            System.out.println("Conexión exitosa");
            conexion.close();
        } catch (SQLException e){
            System.out.println("Error al comectar con MySQL");
            e.printStackTrace();
        }
    }

}
package cl.gestionemergencia.dao;

import cl.gestionemergencia.database.Conexion;
import cl.gestionemergencia.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminDAO {
    public List<Admin> listar() throws SQLException {
        List<Admin> administradores = new ArrayList<>();
        String sql = """
            SELECT *
            FROM usuarios u
            INNER JOIN administradores a
            ON u.id = a.id_usuario
        """;
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Admin admin = new Admin(
                        rs.getInt("id"),
                        rs.getString("rut"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("email"),
                        rs.getString("telefono"),
                        Rol.valueOf(rs.getString("rol")),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getBoolean("activo"),
                        rs.getString("cargo")
                );
                administradores.add(admin);
            }
        }
        return administradores;
    }
}
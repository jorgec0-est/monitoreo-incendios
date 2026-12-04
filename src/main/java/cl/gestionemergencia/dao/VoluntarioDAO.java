package cl.gestionemergencia.dao;

import cl.gestionemergencia.database.Conexion;
import cl.gestionemergencia.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VoluntarioDAO {

    public List<Voluntario> listar() throws SQLException {

        List<Voluntario> voluntarios = new ArrayList<>();

        String sql = """
            SELECT *
            FROM usuarios u
            INNER JOIN voluntarios v
            ON u.id = v.id_usuario
        """;

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Voluntario vol = new Voluntario(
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
                        rs.getDate("fecha_ingreso").toLocalDate(),
                        rs.getBoolean("disponibilidad"),
                        rs.getString("descripcion")
                );

                voluntarios.add(vol);
            }
        }

        return voluntarios;
    }
}
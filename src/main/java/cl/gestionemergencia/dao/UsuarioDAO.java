package cl.gestionemergencia.dao;

import cl.gestionemergencia.model.*;
import cl.gestionemergencia.database.Conexion;
import java.sql.*;

public class UsuarioDAO {

    public boolean insertar(Usuario usuario) throws SQLException {

        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser null");
        }

        boolean esVoluntario = usuario instanceof Voluntario;
        boolean esAdmin = usuario instanceof Admin;

        if (!esVoluntario && !esAdmin) {
            throw new IllegalArgumentException("Tipo de usuario no válido");
        }

        if (esVoluntario && usuario.getRol() != Rol.VOLUNTARIO) {
            throw new IllegalArgumentException("El rol no coincide con el tipo de usuario");
        }

        if (esAdmin && usuario.getRol() != Rol.ADMIN) {
            throw new IllegalArgumentException("El rol no coincide con el tipo de usuario");
        }

        String sqlUsuario = """
            INSERT INTO usuarios
            (rut, nombre, apellido, email, telefono,
             rol, username, password, activo)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection con = Conexion.conectar()) {

            con.setAutoCommit(false);

            try {
                int idGenerado;

                // Insertar datos comunes
                try (PreparedStatement ps = con.prepareStatement(
                        sqlUsuario, Statement.RETURN_GENERATED_KEYS)) {

                    ps.setString(1, usuario.getRut());
                    ps.setString(2, usuario.getNombre());
                    ps.setString(3, usuario.getApellido());
                    ps.setString(4, usuario.getEmail());
                    ps.setString(5, usuario.getTelefono());
                    ps.setString(6, usuario.getRol().name());
                    ps.setString(7, usuario.getUsername());
                    ps.setString(8, usuario.getPassword());
                    ps.setBoolean(9, usuario.isActivo());

                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        if (!rs.next()) {
                            throw new SQLException("No se generó el ID del usuario");
                        }

                        idGenerado = rs.getInt(1);
                    }
                }

                // Insertar datos específicos del tipo de usuario
                if (usuario instanceof Voluntario) {

                    Voluntario vol = (Voluntario) usuario;

                    String sqlVoluntario = """
                        INSERT INTO voluntarios
                        (id_usuario, fecha_ingreso, disponibilidad, descripcion)
                        VALUES (?, ?, ?, ?)
                    """;

                    try (PreparedStatement ps = con.prepareStatement(sqlVoluntario)) {
                        ps.setInt(1, idGenerado);
                        ps.setDate(2, Date.valueOf(vol.getFechaIngreso()));
                        ps.setBoolean(3, vol.isDisponibilidad());
                        ps.setString(4, vol.getDescripcion());

                        ps.executeUpdate();
                    }

                } else if (usuario instanceof Admin) {

                    Admin admin = (Admin) usuario;

                    String sqlAdmin = """
                        INSERT INTO administradores
                        (id_usuario, cargo)
                        VALUES (?, ?)
                    """;

                    try (PreparedStatement ps = con.prepareStatement(sqlAdmin)) {
                        ps.setInt(1, idGenerado);
                        ps.setString(2, admin.getCargo());

                        ps.executeUpdate();
                    }
                }

                con.commit();

                // Actualizar el ID del objeto Java
                usuario.setId(idGenerado);

                return true;

            } catch (SQLException | RuntimeException e) {
                con.rollback();
                throw e;
            }
        }
    }
}
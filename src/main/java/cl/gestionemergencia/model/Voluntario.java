package cl.gestionemergencia.model;

import java.time.LocalDate;

public class Voluntario extends Usuario {
    private LocalDate fechaIngreso;
    public boolean disponibilidad;
    public String descripcion;

    public Voluntario(int id, String rut, String nombre, String apellido, String email, String telefono, Rol rol,
                      String username, String password, boolean activo, LocalDate fechaIngreso, boolean disponibilidad, String descripcion) {
        super(id, rut, nombre, apellido, email, telefono, rol, username, password, activo);
        this.fechaIngreso = fechaIngreso;
        this.disponibilidad = disponibilidad;
        this.descripcion = descripcion;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public boolean isDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

}

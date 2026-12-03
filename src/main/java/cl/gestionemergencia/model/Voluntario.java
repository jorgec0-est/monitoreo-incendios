package cl.gestionemergencia.model;

import java.time.LocalDate;

public class Voluntario extends Usuario {
    private LocalDate fechaIngreso;
    public boolean disponibilidad;
    public String descripcion;


    public Voluntario(int id, String username, String password, String nombre, String apellido, Rol rol,
                      String compania, boolean activo, LocalDate fechaIngreso, boolean disponibilidad,
                      String descripcion) {
        super(id, username, password, nombre, apellido, rol, compania, activo);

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

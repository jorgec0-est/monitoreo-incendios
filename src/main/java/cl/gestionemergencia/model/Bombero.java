package cl.gestionemergencia.model;

public class Bombero {
  private String rut;
  private String nombre;
  private String compania;
  private String especialidad;
  private boolean disponible;

  public Bombero() {
  }
  public Bombero(String rut, String nombre, String compania, String especialidad, boolean disponible) {
        this.rut = rut;
        this.nombre = nombre;
        this.compania = compania;
        this.especialidad = especialidad;
        this.disponible = disponible;
    }

  public String getRut() {
    return rut;
  }
  public void setRut(String rut) {
    this.rut = rut;
  }
  public String getNombre() {
    return nombre;
  }
  public void setNombre(String nombre) {
    this.nombre = nombre;
  }
  public String getCompania() {
    return compania;
  }
  public void setCompania(String compania) {
    this.compania = compania;
  }
  public String getEspecialidad() {
    return especialidad;
  }
  public void setEspecialidad(String especialidad) {
    this.especialidad = especialidad;
  }
  public boolean isDisponible() {
    return disponible;
  }
  public void setDisponible(boolean disponible) {
    this.disponible = disponible;
  }

  @Override
  public String toString() {
    return nombre + " (" + compania + ") - " + (disponible ? "Disponible" : "No disponible");
  }
}

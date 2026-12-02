package cl.gestionemergencia.model;
import java.time.LocalDate;

public class Voluntario extends Bombero {
  private int numeroRegistro;
  private LocalDate fechaIngreso;
  private String turnoGuardia;

  public Voluntario() {
    super();
  }
  public Voluntario(String rut,
                    String nombre,
                    String compania,
                    String especialidad,
                    boolean disponible,
                    int numeroRegistro,
                    LocalDate fechaIngreso,
                    String turnoGuardia) {
    super(rut, nombre, compania, especialidad, disponible);
    this.numeroRegistro = numeroRegistro;
    this.fechaIngreso = fechaIngreso;
    this.turnoGuardia = turnoGuardia;
  } 
  public int getNumeroRegistro() {
    return numeroRegistro;
  }
  public void setNumeroRegistro(int numeroRegistro) {
    this.numeroRegistro = numeroRegistro;
  }
  public LocalDate getFechaIngreso() {
    return fechaIngreso;
  }
  public void setFechaIngreso(LocalDate fechaIngreso) {
    this.fechaIngreso = fechaIngreso;
  }
  public String getTurnoGuardia() {
    return turnoGuardia;
  }
  public void setTurnoGuardia(String turnoGuardia) {
    this.turnoGuardia = turnoGuardia;
  }
}

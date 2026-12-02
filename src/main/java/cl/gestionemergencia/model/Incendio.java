package cl.gestionemergencia.model;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Incendio {
  public enum NivelAlarma {
    PRIMERA_ALARMA,
    SEGUNDA_ALARMA,
    TERCERA_ALARMA,
    FORESTAL,
    ESTRUCTURAL
  }
  public enum EstadoEmergencia {
    ACTIVO,
    EN_CONTROL,
    CONTROLADO
  }
  private String codigo;
  private String direccion;
  private String comuna;
  private NivelAlarma tipoAlarma;
  private EstadoEmergencia estado;
  private LocalDateTime fechaHoraReporte;
  private List<Bombero> bomberosAsignados;

  public Incendio() {
      this.fechaHoraReporte = LocalDateTime.now();
      this.estado = EstadoEmergencia.ACTIVO;
      this.bomberosAsignados = new ArrayList<>();
  }

  public Incendio(String codigo, String direccion, String comuna, NivelAlarma tipoAlarma) {
      this();
      this.codigo = codigo;
      this.direccion = direccion;
      this.comuna = comuna;
      this.tipoAlarma = tipoAlarma;
  }
  public void asignarBombero(Bombero bombero) {
    if (bombero != null && !bomberosAsignados.contains(bombero)) {
      bomberosAsignados.add(bombero);
      bombero.setDisponible(false);
  }
  public void liberarBomberos() {
    for (Bombero b : bomberosAsignados) {
      b.setDisponible(true);
    }
    this.estado = EstadoEmergencia.CONTROLADO;
  }
  public String getCodigo() {
    return codigo;
  }
  public void setCodigo(String codigo) {
    this.codigo = codigo;
  }
  public String getDireccion() {
    return direccion;
  }
  public void setDireccion(String direccion) {
    this.direccion = direccion;
  }
  public String getComuna() {
    return comuna;
  }
  public void setComuna(String comuna) {
    this.comuna = comuna;
  }
  public NivelAlarma getTipoAlarma() {
    return tipoAlarma;
  }
  public void setTipoAlarma(NivelAlarma tipoAlarma) {
    this.tipoAlarma = tipoAlarma;
  }
  public EstadoEmergencia getEstado() {
    return estado;
  }
  public void setEstado(EstadoEmergencia estado) {
    this.estado = estado;
  }
  public LocalDateTime getFechaHoraReporte() {
    return fechaHoraReporte;
  }
  public void setFechaHoraReporte(LocalDateTime fechaHoraReporte) {
    this.fechaHoraReporte = fechaHoraReporte;
  }
  public List<Bombero> getBomberosAsignados() {
    return bomberosAsignados;
  }
}
}
  

package cl.gestionemergencia.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


public class Incendio {

    private int id;
    private String codigo;
    private String direccion;
    private String comuna;
    private NivelAlarma tipoAlarma;
    private EstadoEmergencia estado;
    private LocalDateTime fechaHoraReporte;
    private List<Voluntario> bomberosAsignados;
    private String descripcion;

    public Incendio(int id, String codigo, String direccion, String comuna, NivelAlarma tipoAlarma,
                    EstadoEmergencia estado, LocalDateTime fechaHoraReporte,
                    List<Voluntario> bomberosAsignados, String descripcion) {
        this.id = id;
        this.codigo = codigo;
        this.direccion = direccion;
        this.comuna = comuna;
        this.tipoAlarma = tipoAlarma;
        this.estado = estado;
        this.fechaHoraReporte = fechaHoraReporte;
        this.bomberosAsignados = bomberosAsignados;
        this.descripcion = descripcion;
    }

    // Revisar
    public void liberarBomberos() {
        for (Voluntario b : bomberosAsignados) {
            b.setDisponibilidad(true);
        }
        this.estado = EstadoEmergencia.CONTROLADO;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setBomberosAsignados(List<Voluntario> bomberosAsignados) {
        this.bomberosAsignados = bomberosAsignados;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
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

    public List<Voluntario> getBomberosAsignados() {
        return bomberosAsignados;
    }
}
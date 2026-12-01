package cl.gestionemergencia.model;
import java.util.Objects;

public class Usuario {

    private int id;
    private String username;
    private String password;
    private String nombreCompleto;
    private String rol;       
    private String compania;  
    private boolean activo;

    public Usuario() {
        this.activo = true;
    }
    public Usuario(int id, String username, String password, String nombreCompleto, String rol, String compania, boolean activo) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.nombreCompleto = nombreCompleto;
        this.rol = rol;
        this.compania = compania;
        this.activo = activo;
    }
    public Usuario(String username, String password, String rol) {
        this.username = username;
        this.password = password;
        this.rol = rol;
        this.activo = true;
    }
    public boolean validarCredenciales(String usuarioIngresado, String passwordIngresada) {
        if (!activo || usuarioIngresado == null || passwordIngresada == null) {
            return false;
        }
        return this.username.equals(usuarioIngresado) && this.password.equals(passwordIngresada);
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getNombreCompleto() {
        return nombreCompleto;
    }
    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
    public String getRol() {
        return rol;
    }
    public void setRol(String rol) {
        this.rol = rol;
    }
    public String getCompania() {
        return compania;
    }
    public void setCompania(String compania) {
        this.compania = compania;
    }
    public boolean isActivo() {
        return activo;
    }
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    public String toString() {
        return nombreCompleto != null && !nombreCompleto.isBlank()
                ? nombreCompleto + " (" + rol + ")"
                : username;
    }
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Usuario usuario)) return false;
        return id == usuario.id && Objects.equals(username, usuario.username);
    }
    public int hashCode() {
        return Objects.hash(id, username);
    }
}

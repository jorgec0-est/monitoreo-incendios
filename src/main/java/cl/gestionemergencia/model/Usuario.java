package cl.gestionemergencia.model;

import java.util.Objects;

public abstract class Usuario {

    protected int id;
    // Login
    protected String username;
    protected String password;

    protected String nombre;
    protected String apellido;
    protected Rol rol;
    protected String compania;
    protected boolean activo;

    public Usuario(int id, String username, String password, String nombre, String apellido, Rol rol, String compania, boolean activo) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.nombre = nombre;
        this.apellido = apellido;
        this.rol = rol;
        this.compania = compania;
        this.activo = activo;
    }

    // Verificar en un futuro
    public boolean validarCredenciales(String usuarioIngresado, String passwordIngresada) {
        if (!activo || usuarioIngresado == null || passwordIngresada == null) {
            return false;
        }
        return this.username.equals(usuarioIngresado) && this.password.equals(passwordIngresada);
    }

    // Getters y setter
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

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    // Revisar
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Usuario usuario)) return false;
        return id == usuario.id && Objects.equals(username, usuario.username);
    }

    //  Revisar
    public int hashCode() {
        return Objects.hash(id, username);
    }
}

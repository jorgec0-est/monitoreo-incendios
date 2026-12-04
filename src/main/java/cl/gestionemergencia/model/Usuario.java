package cl.gestionemergencia.model;

import java.util.Objects;

public abstract class Usuario {

    protected int id;
    protected String rut;
    // Login
    protected String nombre;
    protected String apellido;
    protected String email;
    protected String telefono;
    protected Rol rol;
    protected String username;
    protected String password;
    protected boolean activo;

    public Usuario(int id, String rut, String nombre, String apellido, String email, String telefono, Rol rol,
                   String username, String password, boolean activo) {
        this.id = id;
        this.rut = rut;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
        this.rol = rol;
        this.username = username;
        this.password = password;
        this.activo = activo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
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

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    // Verificar en un futuro
    public boolean validarCredenciales(String usuarioIngresado, String passwordIngresada) {
        if (!activo || usuarioIngresado == null || passwordIngresada == null) {
            return false;
        }
        return this.username.equals(usuarioIngresado) && this.password.equals(passwordIngresada);
    }

}

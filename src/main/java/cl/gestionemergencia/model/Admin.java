package cl.gestionemergencia.model;

public class Admin {
  private String id;
  private String usuario;
  private String password;
  private String nombreCompleto;
  private String rol;

  public Admin() {
  }
  public Admin(String id, String usuario, String password, String nombreCompleto, String rol) {
    this.id = id;
    this.usuario = usuario;
    this.password = password;
    this.nombreCompleto = nombreCompleto;
    this.rol = rol;
  }
  public boolean validarCredenciales(String usuarioIngresado, String passwordIngresada) {
    if (usuarioIngresado == null || passwordIngresada == null) {
        return false;
    }
    return this.usuario.equals(usuarioIngresado.trim())
           && this.password.equals(passwordIngresada.trim());
  }
  public String getId() {
    return id;
  }
  public void setId(String id) {
    this.id = id;
  }
  public String getUsuario() {
    return usuario;
  }
  public void setUsuario(String usuario) {
    this.usuario = usuario;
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
}

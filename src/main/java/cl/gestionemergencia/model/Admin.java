package cl.gestionemergencia.model;
import java.util.Objects;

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
  public boolean validarCredenciales
}

package cl.gestionemergencia.model;

public class Admin extends Usuario{
    private String cargo;

    public Admin(int id, String rut, String nombre, String apellido, String email, String telefono, Rol rol,
                 String username, String password, boolean activo, String cargo) {
        super(id, rut, nombre, apellido, email, telefono, rol, username, password, activo);
        this.cargo = cargo;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
}

package cl.gestionemergencia.model;

public class Admin extends Usuario{
    private String cargo;

    public Admin(int id, String username, String password, String nombre, String apellido,
                 Rol rol, String compania, boolean activo, String cargo) {
        super(id, username, password, nombre, apellido, rol, compania, activo);
        this.cargo = cargo;
    }

}

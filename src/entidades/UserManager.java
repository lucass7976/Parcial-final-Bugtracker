package entidades;

public class UserManager extends Usuario {
    private String nivelAcceso;

    public UserManager(int id, String nombre, String perfil, String nivelAcceso) {
        super(id, nombre, perfil);
        this.nivelAcceso = nivelAcceso;
    }

    public String getNivelAcceso() { return nivelAcceso; }
    public void setNivelAcceso(String nivelAcceso) { this.nivelAcceso = nivelAcceso; }
}
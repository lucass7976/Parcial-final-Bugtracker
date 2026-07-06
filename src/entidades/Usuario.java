package entidades;

public class Usuario {
    protected int id;
    protected String nombre;
    protected String perfil;

    public Usuario(int id, String nombre, String perfil) {
        this.id = id;
        this.nombre = nombre;
        this.perfil = perfil;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getPerfil() { return perfil; }
    public void setPerfil(String perfil) { this.perfil = perfil; }
}
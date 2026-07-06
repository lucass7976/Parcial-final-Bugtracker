package entidades;

public class Incidencia {
    private int id;
    private String descripcion;
    private int horasEstimadas;
    private int horasInvertidas;
    private String estado;
    private int proyectoId;

    public Incidencia(int id, String descripcion, int horasEstimadas, int horasInvertidas, String estado, int proyectoId) {
        this.id = id;
        this.descripcion = descripcion;
        this.horasEstimadas = horasEstimadas;
        this.horasInvertidas = horasInvertidas;
        this.estado = estado;
        this.proyectoId = proyectoId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public int getHorasEstimadas() { return horasEstimadas; }
    public void setHorasEstimadas(int horasEstimadas) { this.horasEstimadas = horasEstimadas; }
    public int getHorasInvertidas() { return horasInvertidas; }
    public void setHorasInvertidas(int horasInvertidas) { this.horasInvertidas = horasInvertidas; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public int getProyectoId() { return proyectoId; }
    public void setProyectoId(int proyectoId) { this.proyectoId = proyectoId; }
}
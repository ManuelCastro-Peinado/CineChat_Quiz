package es.studium.chatquiz;
public class Sala {
    private int idSala;
    private String nombreSala;
    private String descripcion;
    private int totalMiembros;
    public Sala(int idSala, String nombreSala, String descripcion, int totalMiembros) {
        this.idSala = idSala;
        this.nombreSala = nombreSala;
        this.descripcion = descripcion;
        this.totalMiembros = totalMiembros;
    }
    public int getIdSala() {
        return idSala;
    }
    public void setIdSala(int idSala) {
        this.idSala = idSala;
    }
    public String getNombreSala() {
        return nombreSala;
    }
    public void setNombreSala(String nombreSala) {
        this.nombreSala = nombreSala;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public int getTotalMiembros() {
        return totalMiembros;
    }
    public void setTotalMiembros(int totalMiembros) {
        this.totalMiembros = totalMiembros;
    }
}
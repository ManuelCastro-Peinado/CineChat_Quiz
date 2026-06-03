package es.studium.chatquiz;
public class Mensaje {
    int idMensaje;
    String username;
    String contenido;
    String fechaCreacion;
    public Mensaje(int idMensaje, String username, String contenido, String fechaCreacion) {
        this.idMensaje = idMensaje;
        this.username = username;
        this.contenido = contenido;
        this.fechaCreacion = fechaCreacion;
    }
    public int getIdMensaje() {
        return idMensaje;
    }
    public void setIdMensaje(int idMensaje) {
        this.idMensaje = idMensaje;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getContenido() {
        return contenido;
    }
    public void setContenido(String contenido) {
        this.contenido = contenido;
    }
    public String getFechaCreacion() {
        return fechaCreacion;
    }
    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
}
public class Tarea {

    private String titulo;
    private String descripcion;
    private boolean completada;

    public Tarea(String titulo, String descripcion) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        completada = false;
    }
    public String getTitulo() {
        return titulo;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public boolean isCompletada() {
        return completada;
    }
    public void setCompletada(boolean estado) {
        completada = estado;
    }
    public void mostrar() {
        if (completada) {
            System.out.println("[X] " + titulo);
        } else {
            System.out.println("[ ] " + titulo);
        }
        System.out.println("Descripcion: " + descripcion);
    }
}
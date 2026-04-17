public class ListaDeTareas {

    private Tarea[] tareas = new Tarea[100];
    public int cantidad = 0;

    public void agregarTarea(Tarea t) {
        if (cantidad < 100) {
            tareas[cantidad] = t;
            cantidad++;
        }
    }
    public void mostrarTodas() {
        for (int i = 0; i < cantidad; i++) {
            System.out.println("Indice: " + (i + 1));
            tareas[i].mostrar();
        }
    }
    public void cambiarEstado(int indice) {
        if (indice >= 0 && indice < cantidad) {
            boolean actual = tareas[indice].isCompletada();
            tareas[indice].setCompletada(!actual);
        }
    }
    public boolean obtenerEstado(int indice) {
        if (indice >= 0 && indice < cantidad) {
            return tareas[indice].isCompletada();
        }
        return false;
    }
    public int buscarPorTitulo(String texto) {
        for (int i = 0; i < cantidad; i++) {
            if (tareas[i].getTitulo().contains(texto)) {
                return i;
            }
        }
        return -1;
    }
    public void eliminarTarea(int indice) {
        if (indice >= 0 && indice < cantidad) {
            for (int i = indice; i < cantidad - 1; i++) {
                tareas[i] = tareas[i + 1];
            }
            System.out.println ("Tarea eliminada.");
            cantidad--;
        }
    }
}
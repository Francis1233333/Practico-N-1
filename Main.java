import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ListaDeTareas lista = new ListaDeTareas();

        int opcion;

        do {
            System.out.println("\n");
            System.out.println("1- Agregar tarea");
            System.out.println("2- Mostrar todas");
            System.out.println("3- Cambiar estado");
            System.out.println("4- Buscar por titulo");
            System.out.println("5- Eliminar tarea");
            System.out.println("6- Salir");
            System.out.print("Opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Titulo: ");
                    String titulo = sc.nextLine();
                    System.out.print("Descripcion: ");
                    String desc = sc.nextLine();
                    lista.agregarTarea(new Tarea(titulo, desc));
                    break;

                case 2:
                    if (lista.cantidad == 0) {
                        System.out.println("No hay tareas");
                    } else {
                        lista.mostrarTodas();
                    }
                    break;

                case 3:
                    if (lista.cantidad == 0){
                        System.out.println("No hay tareas para cambiar estado");
                    }else{
                        System.out.print("Indice: ");
                        int i = sc.nextInt();

                        if (i < 1 || i > lista.cantidad){
                            System.out.println("No hay tareas guardadas en ese indice");
                        }else{
                            lista.cambiarEstado(i - 1);
                            boolean estado = lista.obtenerEstado(i - 1);
                            if (estado){
                                System.out.println("La tarea está COMPLETADA");
                            }else{
                                System.out.println("La tarea está INCOMPLETA");
                            }
                        }
                    }
                    break;

                case 4:
                    if (lista.cantidad == 0){
                        System.out.println("No hay tareas cargadas");
                    }else{
                        System.out.print("Texto: ");
                        String texto = sc.nextLine();
                        int pos = lista.buscarPorTitulo(texto);
                        if (pos == -1){
                            System.out.println("No se encontró ninguna tarea con ese titulo");
                        }else{
                            System.out.println("Encontrado en indice: " + (pos + 1));
                        }
                    }
                        break;
                case 5:
                    if (lista.cantidad == 0){
                        System.out.println("No hay tareas para eliminar");
                    }else {
                        System.out.print("Indice: ");
                        int elim = sc.nextInt();
                        if (elim < 1 || elim > lista.cantidad){
                            System.out.println("No hay tareas guardadas en ese indice");
                        }else {
                            lista.eliminarTarea(elim - 1);
                        }
                    }
                    break;
                    case 6:
                        System.out.println ("Ha salido del programa.");
                        break;
                    default:
                        System.out.println("Opción inválida");
            }
        } while (opcion != 6);
        
        sc.close();
    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ListaReproduccion miLista = new ListaReproduccion();
        int opcion = 0;

        // Bucle infinito para el menú hasta que el usuario decida salir
        while (opcion != 8) {
            System.out.println("\n--- GESTOR DE PLAYLIST ---");
            System.out.println("1. Agregar canción al inicio");
            System.out.println("2. Agregar canción al final");
            System.out.println("3. Agregar canción después de otra");
            System.out.println("4. Buscar canción (por Título)");
            System.out.println("5. Eliminar canción (por ID)");
            System.out.println("6. Reproducir siguiente canción");
            System.out.println("7. Mostrar lista y duración total");
            System.out.println("8. Salir");
            System.out.print("Elige una opción: ");

            // Leemos la opción como String y la convertimos a entero.
            // Esto evita errores si el usuario escribe una letra por error.
            try {
                opcion = Integer.parseInt(teclado.nextLine());
            } catch (Exception e) {
                System.out.println("Por favor, ingresa un número válido.");
                continue; // Salta el resto del bucle y vuelve a mostrar el menú
            }

            switch (opcion) {
                case 1:
                    Cancion c1 = pedirDatosCancion(teclado);
                    miLista.agregarAlInicio(c1);
                    break;
                case 2:
                    Cancion c2 = pedirDatosCancion(teclado);
                    miLista.agregarAlFinal(c2);
                    break;
                case 3:
                    System.out.print("Ingresa el título de la canción después de la cual quieres insertar: ");
                    String tituloRef = teclado.nextLine();
                    Cancion c3 = pedirDatosCancion(teclado);
                    miLista.agregarDespuesDe(c3, tituloRef);
                    break;
                case 4:
                    System.out.print("Ingresa el título a buscar: ");
                    String tituloBuscar = teclado.nextLine();
                    miLista.buscarPorTitulo(tituloBuscar);
                    break;
                case 5:
                    System.out.print("Ingresa el ID a eliminar: ");
                    int idEliminar = Integer.parseInt(teclado.nextLine());
                    miLista.eliminarPorId(idEliminar);
                    break;
                case 6:
                    miLista.reproducirSiguiente();
                    break;
                case 7:
                    System.out.println("\n--- LISTA ACTUAL ---");
                    miLista.mostrarLista();
                    miLista.mostrarDuracionTotal();
                    break;
                case 8:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
        teclado.close();
    }

    // Método auxiliar para no repetir el código de pedir datos
    public static Cancion pedirDatosCancion(Scanner teclado) {
        System.out.print("ID de la canción: ");
        int id = Integer.parseInt(teclado.nextLine());
        System.out.print("Título: ");
        String titulo = teclado.nextLine();
        System.out.print("Artista: ");
        String artista = teclado.nextLine();
        System.out.print("Duración en segundos: ");
        int duracion = Integer.parseInt(teclado.nextLine());

        return new Cancion(id, titulo, artista, duracion);
    }
}

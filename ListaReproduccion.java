public class ListaReproduccion {
    public Nodo cabeza; // El primer elemento de la lista
    public Nodo cola;   // El último elemento de la lista
    public Nodo actual; // Para simular la canción que está sonando

    public ListaReproduccion() {
        this.cabeza = null;
        this.cola = null;
        this.actual = null;
    }

    // --- 1. INSERCIONES ---

    // Insertar al inicio
    public void agregarAlInicio(Cancion cancion) {
        Nodo nuevoNodo = new Nodo(cancion);
        if (cabeza == null) { // Si la lista está vacía
            cabeza = nuevoNodo;
            cola = nuevoNodo;
        } else { // Si ya hay canciones
            nuevoNodo.siguiente = cabeza;
            cabeza = nuevoNodo;
        }
        System.out.println("Canción agregada al inicio.");
    }

    // Insertar al final
    public void agregarAlFinal(Cancion cancion) {
        Nodo nuevoNodo = new Nodo(cancion);
        if (cabeza == null) { // Si está vacía
            cabeza = nuevoNodo;
            cola = nuevoNodo;
        } else { // Si ya hay canciones, usamos la cola
            cola.siguiente = nuevoNodo;
            cola = nuevoNodo;
        }
        System.out.println("Canción agregada al final.");
    }

    // Insertar después de una canción específica (por título)
    public void agregarDespuesDe(Cancion cancionNueva, String tituloReferencia) {
        if (cabeza == null) {
            System.out.println("La lista está vacía. No se encontró la referencia.");
            return;
        }

        Nodo actualAux = cabeza;
        boolean encontrada = false;

        while (actualAux != null) {
            if (actualAux.cancion.titulo.equalsIgnoreCase(tituloReferencia)) {
                encontrada = true;
                Nodo nuevoNodo = new Nodo(cancionNueva);
                nuevoNodo.siguiente = actualAux.siguiente;
                actualAux.siguiente = nuevoNodo;

                // Si insertamos después de la cola, actualizamos la cola
                if (actualAux == cola) {
                    cola = nuevoNodo;
                }
                System.out.println("Canción insertada después de: " + tituloReferencia);
                break;
            }
            actualAux = actualAux.siguiente;
        }

        if (!encontrada) {
            System.out.println("No se encontró la canción de referencia.");
        }
    }

    // --- 2. BÚSQUEDA ---

    public void buscarPorTitulo(String titulo) {
        Nodo actualAux = cabeza;
        int posicion = 1;
        boolean encontrada = false;

        while (actualAux != null) {
            if (actualAux.cancion.titulo.equalsIgnoreCase(titulo)) {
                System.out.println("Encontrada en posición " + posicion + ": " + actualAux.cancion.toString());
                encontrada = true;
            }
            actualAux = actualAux.siguiente;
            posicion++;
        }

        if (!encontrada) {
            System.out.println("No se encontró ninguna canción con ese título.");
        }
    }

    public void buscarPorArtista(String artista) {
        Nodo actualAux = cabeza;
        int posicion = 1;
        boolean encontrada = false;

        while (actualAux != null) {
            if (actualAux.cancion.artista.equalsIgnoreCase(artista)) {
                System.out.println("Encontrada en posición " + posicion + ": " + actualAux.cancion.toString());
                encontrada = true;
            }
            actualAux = actualAux.siguiente;
            posicion++;
        }

        if (!encontrada) {
            System.out.println("No se encontraron canciones de ese artista.");
        }
    }

    // --- 3. ELIMINACIÓN ---

    public void eliminarPorId(int id) {
        if (cabeza == null) {
            System.out.println("La lista está vacía.");
            return;
        }

        // Caso 1: El ID está en la cabeza
        if (cabeza.cancion.id == id) {
            cabeza = cabeza.siguiente;
            if (cabeza == null) { // Si se quedó vacía
                cola = null;
            }
            System.out.println("Canción eliminada (era la primera).");
            return;
        }

        // Caso 2: Buscar en el resto de la lista
        Nodo actualAux = cabeza;
        Nodo anterior = null;

        while (actualAux != null && actualAux.cancion.id != id) {
            anterior = actualAux;
            actualAux = actualAux.siguiente;
        }

        if (actualAux == null) {
            System.out.println("No se encontró el ID.");
        } else {
            // Si el que eliminamos es la cola, actualizamos la cola
            if (actualAux == cola) {
                cola = anterior;
            }
            anterior.siguiente = actualAux.siguiente;
            System.out.println("Canción eliminada.");
        }
    }

    // Eliminar por título (lógica similar a la de ID)
    public void eliminarPorTitulo(String titulo) {
        if (cabeza == null) {
            System.out.println("La lista está vacía.");
            return;
        }

        if (cabeza.cancion.titulo.equalsIgnoreCase(titulo)) {
            cabeza = cabeza.siguiente;
            if (cabeza == null) cola = null;
            System.out.println("Canción eliminada (era la primera).");
            return;
        }

        Nodo actualAux = cabeza;
        Nodo anterior = null;

        while (actualAux != null && !actualAux.cancion.titulo.equalsIgnoreCase(titulo)) {
            anterior = actualAux;
            actualAux = actualAux.siguiente;
        }

        if (actualAux == null) {
            System.out.println("No se encontró el título.");
        } else {
            if (actualAux == cola) {
                cola = anterior;
            }
            anterior.siguiente = actualAux.siguiente;
            System.out.println("Canción eliminada.");
        }
    }

    // --- 4. SIMULACIÓN Y EXTRAS ---

    // Mostrar la lista entera
    public void mostrarLista() {
        if (cabeza == null) {
            System.out.println("La lista está vacía.");
            return;
        }
        Nodo actualAux = cabeza;
        int i = 1;
        while (actualAux != null) {
            System.out.println(i + ". " + actualAux.cancion.toString());
            actualAux = actualAux.siguiente;
            i++;
        }
    }

    // Duración total acumulada
    public void mostrarDuracionTotal() {
        int total = 0;
        Nodo actualAux = cabeza;
        while (actualAux != null) {
            total = total + actualAux.cancion.duracionSegundos;
            actualAux = actualAux.siguiente;
        }
        System.out.println("Duración total de la lista: " + total + " segundos.");
    }

    // Simular "Reproducir siguiente"
    public void reproducirSiguiente() {
        if (cabeza == null) {
            System.out.println("La lista está vacía.");
            return;
        }

        if (actual == null) {
            actual = cabeza; // Si es la primera vez que le da play, empieza en la cabeza
        } else {
            actual = actual.siguiente; // Si no, avanza a la siguiente
        }

        if (actual != null) {
            System.out.println("Reproduciendo ahora: " + actual.cancion.titulo + " de " + actual.cancion.artista);
        } else {
            System.out.println("Llegaste al final de la lista. Reiniciando...");
            actual = cabeza; // Volvemos al inicio
            System.out.println("Reproduciendo ahora: " + actual.cancion.titulo + " de " + actual.cancion.artista);
        }
    }
}

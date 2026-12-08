public class Nodo {
    public Cancion cancion; // El dato que guarda
    public Nodo siguiente;  // El puntero al siguiente nodo

    public Nodo(Cancion cancion) {
        this.cancion = cancion;
        this.siguiente = null; // Al principio no apunta a nadie
    }
}

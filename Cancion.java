public class Cancion {
    // Atributos de la canción
    public int id;
    public String titulo;
    public String artista;
    public int duracionSegundos;

    // Constructor para crear una canción nueva
    public Cancion(int id, String titulo, String artista, int duracionSegundos) {
        this.id = id;
        this.titulo = titulo;
        this.artista = artista;
        this.duracionSegundos = duracionSegundos;
    }

    // Método para mostrar la canción de forma bonita cuando la imprimamos
    @Override
    public String toString() {
        return "ID: " + id + " | Título: " + titulo + " | Artista: " + artista + " | Duración: " + duracionSegundos + " segs";
    }
}


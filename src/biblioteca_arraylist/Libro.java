package biblioteca_arraylist;

public class Libro {

    String titulo;
    String autor;
    Genero genero;

    public Libro(String titulo, String autor, Genero genero) {
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
    }

    public String toString() {
        return titulo + " - " + autor + " (" + genero + ")";
    }
}
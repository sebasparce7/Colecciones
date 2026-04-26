package hashmap;

import java.util.HashMap;
import java.util.Scanner;

public class BibliotecaHashMap {

    public static void main(String[] args) {

        HashMap<String, LibroHM> biblioteca = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        biblioteca.put("quijote", new LibroHM("Quijote", "Cervantes"));
        biblioteca.put("romeo y julieta", new LibroHM("Romeo y Julieta", "Shakespeare"));
        biblioteca.put("la celestina", new LibroHM("La Celestina", "Fernando de Rojas"));
        biblioteca.put("mio cid", new LibroHM("Mio Cid", "Anonimo"));

        System.out.println("Libros disponibles:");
        for (String clave : biblioteca.keySet()) {
            System.out.println(biblioteca.get(clave));
        }

        System.out.print("\nIntroduce el titulo del libro: ");
        String titulo = sc.nextLine().toLowerCase();

        if (biblioteca.containsKey(titulo)) {
            System.out.println("Libro encontrado:");
            System.out.println(biblioteca.get(titulo));
        } else {
            System.out.println("No existe ese libro.");
        }

        sc.close();
    }
}

class LibroHM {

    String titulo;
    String autor;

    public LibroHM(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    public String toString() {
        return titulo + " - " + autor;
    }
}
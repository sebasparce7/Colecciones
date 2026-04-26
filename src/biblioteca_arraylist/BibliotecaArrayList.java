package biblioteca_arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class BibliotecaArrayList {

    public static void main(String[] args) {

        ArrayList<Libro> disponibles = new ArrayList<>();
        ArrayList<Libro> prestados = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        disponibles.add(new Libro("Quijote", "Cervantes", Genero.NOVELA));
        disponibles.add(new Libro("Romeo y Julieta", "Shakespeare", Genero.TEATRO));

        prestados.add(new Libro("Libro1", "Autor1", Genero.POESIA));

        System.out.print("Libro a pedir: ");
        String titulo = sc.nextLine();

        boolean encontrado = false;

        for (Libro l : disponibles) {
            if (l.titulo.equalsIgnoreCase(titulo)) {
                disponibles.remove(l);
                prestados.add(l);
                System.out.println("Prestado correctamente");
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("No disponible");
        }

        sc.close();
    }
}
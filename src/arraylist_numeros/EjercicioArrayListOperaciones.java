package arraylist_numeros;

import java.util.ArrayList;

public class EjercicioArrayListOperaciones {

    public static void main(String[] args) {

        ArrayList<Integer> lista = new ArrayList<>();

        int tamaño = (int)(Math.random() * 11) + 10;

        for (int i = 0; i < tamaño; i++) {
            lista.add((int)(Math.random() * 101));
        }

        System.out.println(lista);

        int suma = 0;
        for (int n : lista) {
            suma += n;
        }
        System.out.println("Suma: " + suma);

        lista.removeIf(n -> n % 2 == 0);
        System.out.println("Sin pares: " + lista);

        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i) % 3 == 0) {
                lista.set(i, 0);
            }
        }

        System.out.println("Cambios /3: " + lista);
    }
}
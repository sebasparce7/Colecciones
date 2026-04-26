package arraylist_numeros;

import java.util.ArrayList;
import java.util.Collections;
import java.util.TreeSet;

public class EjercicioArrayListTreeSet {

    public static void main(String[] args) {

        ArrayList<Integer> lista = new ArrayList<>();

        for (int i = 0; i < 20; i++) {
            lista.add((int)(Math.random() * 101));
        }

        Collections.sort(lista);
        System.out.println(lista);

        TreeSet<Integer> set = new TreeSet<>(lista);
        System.out.println(set);
    }
}
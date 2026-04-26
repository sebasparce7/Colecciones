package hashmap;

import java.util.HashMap;
import java.util.Scanner;

public class ElizaHashMap {

    public static void main(String[] args) {

        HashMap<String, String> respuestas = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        respuestas.put("hola", "Hola que tal");
        respuestas.put("adios", "Adios");
        respuestas.put("nombre", "Soy Eliza");

        while (true) {
            System.out.print("Tu: ");
            String frase = sc.nextLine().toLowerCase();

            boolean encontrada = false;

            for (String clave : respuestas.keySet()) {
                if (frase.contains(clave)) {
                    System.out.println(respuestas.get(clave));
                    encontrada = true;
                }
            }

            if (!encontrada) {
                System.out.println("No entiendo");
            }
            sc.close();
            }
       
    }
}
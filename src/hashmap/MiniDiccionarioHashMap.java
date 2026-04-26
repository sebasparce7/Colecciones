package hashmap;

import java.util.HashMap;
import java.util.Scanner;

public class MiniDiccionarioHashMap {

    public static void main(String[] args) {

        HashMap<String, String> dic = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        dic.put("casa", "house");
        dic.put("perro", "dog");
        dic.put("gato", "cat");

        int aciertos = 0;

        for (String palabra : dic.keySet()) {

            System.out.print("Traduce " + palabra + ": ");
            String resp = sc.nextLine();

            if (resp.equalsIgnoreCase(dic.get(palabra))) {
                aciertos++;
            }
        }

        System.out.println("Aciertos: " + aciertos);

        sc.close();
    }
}
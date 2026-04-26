package hashmap;

import java.util.HashMap;
import java.util.Scanner;

public class ControlAccesoHashMap {

    public static void main(String[] args) {

        HashMap<String, String> usuarios = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        usuarios.put("admin", "1234");
        usuarios.put("sebas", "1111");

        int intentos = 3;

        while (intentos > 0) {

            System.out.print("Usuario: ");
            String u = sc.nextLine();

            System.out.print("Password: ");
            String p = sc.nextLine();

            if (usuarios.containsKey(u) && usuarios.get(u).equals(p)) {
                System.out.println("Acceso correcto");
                break;
            } else {
                intentos--;
                System.out.println("Error. Intentos: " + intentos);
            }
        }

        sc.close();
    }
}
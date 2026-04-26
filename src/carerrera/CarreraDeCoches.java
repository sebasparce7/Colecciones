package carerrera;

import java.util.ArrayList;
import java.util.Random;

public class CarreraDeCoches {

    public static void main(String[] args) {

        ArrayList<Coche> coches = new ArrayList<>();
        Random r = new Random();

        coches.add(new Coche("Ferrari", 300));
        coches.add(new Coche("BMW", 220));
        coches.add(new Coche("Seat", 150));
        coches.add(new Coche("Fiat", 120));

        int meta = 500;
        boolean fin = false;

        while (!fin) {
            for (Coche c : coches) {
                c.acelerar(r.nextInt(30));
                c.avanzar();
                c.frenar(r.nextInt(10));

                System.out.println(c);

                if (c.getDistancia() >= meta) {
                    fin = true;
                }
            }
            System.out.println("------------");
        }

        System.out.println("Carrera terminada");
    }
}
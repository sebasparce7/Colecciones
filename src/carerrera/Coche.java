package carerrera;

public class Coche {

    private String modelo;
    private int velocidad;
    private int velocidadMax;
    private int distancia;

    public Coche(String modelo, int velocidadMax) {
        this.modelo = modelo;
        this.velocidadMax = velocidadMax;
        this.velocidad = 0;
        this.distancia = 0;
    }

    public void acelerar(int cantidad) {
        velocidad += cantidad;
        if (velocidad > velocidadMax) {
            velocidad = velocidadMax;
        }
    }

    public void frenar(int cantidad) {
        velocidad -= cantidad;
        if (velocidad < 0) {
            velocidad = 0;
        }
    }

    public void avanzar() {
        distancia += velocidad;
    }

    public int getDistancia() {
        return distancia;
    }

    public String getModelo() {
        return modelo;
    }

    public String toString() {
        return modelo + " -> " + distancia + " km";
    }
}
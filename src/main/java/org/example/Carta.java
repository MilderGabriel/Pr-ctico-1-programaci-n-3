package org.example;

public class Carta {
    private String numero;
    private String palo;
    private int posicion;

    public Carta(String numero, String palo, int posicion) {
        this.numero = numero;
        this.palo = palo;
        this.posicion = posicion;
    }
    public int getPosicion() {
        return posicion;
    }
}

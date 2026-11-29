package exerciciosPOO.test;

import exerciciosPOO.dominio.Celular;

public class CelularTest20 {
    public static void main(String[] args) {
        Celular celular1 = new Celular();
        Celular celular2 = new Celular();

        celular1.marca = "Apple";
        celular1.modelo = "iPhone 16";
        celular1.preco = 7500.0;

        celular2.marca = "Motorola";
        celular2.modelo = "Moto G15";
        celular2.preco = 1200.0;

        System.out.println(celular1.marca + " " + celular1.modelo + " é premium? " + celular1.isPremium());
        System.out.println(celular2.marca + " " + celular2.modelo + " é premium? " + celular2.isPremium());
    }
}

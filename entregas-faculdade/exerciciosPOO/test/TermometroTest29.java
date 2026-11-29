package exerciciosPOO.test;

import exerciciosPOO.dominio.Termometro;

public class TermometroTest29 {
    public static void main(String[] args) {
        Termometro termometro = new Termometro();
        termometro.temperaturaAtual = 38.5;

        System.out.println("Temperatura atual: " + termometro.temperaturaAtual);
        System.out.println("Passou do limite de 37.5? " + termometro.passouDoLimite(37.5));
        System.out.println("Passou do limite de 40.0? " + termometro.passouDoLimite(40.0));
    }
}

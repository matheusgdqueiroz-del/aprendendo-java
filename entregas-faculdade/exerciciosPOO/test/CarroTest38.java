package exerciciosPOO.test;

import exerciciosPOO.dominio.Carro;

public class CarroTest38 {
    public static void main(String[] args) {
        Carro carro = new Carro();
        carro.nome = "Civic";
        carro.velocidadeAtual = 40.0;

        System.out.println("Velocidade antes: " + carro.velocidadeAtual);
        carro.acelerar(25.0);
        System.out.println("Velocidade depois: " + carro.velocidadeAtual);
    }
}

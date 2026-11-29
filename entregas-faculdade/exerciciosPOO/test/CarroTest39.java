package exerciciosPOO.test;

import exerciciosPOO.dominio.Carro;

public class CarroTest39 {
    public static void main(String[] args) {
        Carro carro = new Carro();
        carro.nome = "Civic";
        carro.velocidadeAtual = 50.0;

        carro.frear(20.0);
        System.out.println("Velocidade após frear 20: " + carro.velocidadeAtual);

        carro.frear(100.0);
        System.out.println("Velocidade após frear 100 (nunca menor que zero): " + carro.velocidadeAtual);
    }
}

package exerciciosPOO.test;

import exerciciosPOO.dominio.Carro;

public class CarroTest35 {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        carro1.nome = "Civic";
        carro1.velocidadeAtual = 90.0;

        carro2.nome = "Gol";
        carro2.velocidadeAtual = 50.0;

        int limiteDaVia = 60;

        System.out.print(carro1.nome + ": ");
        carro1.imprimirMulta(limiteDaVia);
        System.out.print(carro2.nome + ": ");
        carro2.imprimirMulta(limiteDaVia);
    }
}

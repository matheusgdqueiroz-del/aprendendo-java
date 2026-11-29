package exerciciosPOO.test;

import exerciciosPOO.dominio.Carro;

public class CarroTest23 {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        carro1.nome = "Civic";
        carro1.velocidadeAtual = 95.0;

        carro2.nome = "Gol";
        carro2.velocidadeAtual = 55.0;

        int limiteDaVia = 60;

        System.out.println(carro1.nome + " foi multado? " + carro1.isMultado(limiteDaVia));
        System.out.println(carro2.nome + " foi multado? " + carro2.isMultado(limiteDaVia));
    }
}

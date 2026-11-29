package exerciciosPOO.test;

import exerciciosPOO.dominio.Carro;

public class CarroTest16 {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        carro1.nome = "Fusca";
        carro1.ano = 1975;

        carro2.nome = "Civic";
        carro2.ano = 2022;

        System.out.println(carro1.nome + ": " + carro1.verificarIdadeDoCarro());
        System.out.println(carro2.nome + ": " + carro2.verificarIdadeDoCarro());
    }
}

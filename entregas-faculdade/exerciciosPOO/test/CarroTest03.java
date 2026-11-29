package exerciciosPOO.test;

import exerciciosPOO.dominio.Carro;

public class CarroTest03 {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        carro1.nome = "Fusca";
        carro1.modelo = "1300";
        carro1.ano = 1975;

        carro2.nome = "Civic";
        carro2.modelo = "EXL";
        carro2.ano = 2022;

        System.out.println(carro1.nome + " " + carro1.modelo + " " + carro1.ano);
        System.out.println(carro2.nome + " " + carro2.modelo + " " + carro2.ano);
    }
}

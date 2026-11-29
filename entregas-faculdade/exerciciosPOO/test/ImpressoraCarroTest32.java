package exerciciosPOO.test;

import exerciciosPOO.dominio.Carro;
import exerciciosPOO.dominio.ImpressoraCarro;

public class ImpressoraCarroTest32 {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        carro1.nome = "Civic";
        carro1.modelo = "EXL";
        carro1.ano = 2022;
        carro1.velocidadeAtual = 80.0;

        carro2.nome = "Fusca";
        carro2.modelo = "1300";
        carro2.ano = 1975;
        carro2.velocidadeAtual = 40.0;

        ImpressoraCarro impressora = new ImpressoraCarro();
        impressora.imprime(carro1);
        System.out.println("---------------------");
        impressora.imprime(carro2);
    }
}

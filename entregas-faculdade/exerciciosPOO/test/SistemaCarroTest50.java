package exerciciosPOO.test;

import exerciciosPOO.dominio.CadastroCarro;
import exerciciosPOO.dominio.Carro;
import exerciciosPOO.dominio.ImpressoraCarro;

public class SistemaCarroTest50 {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        CadastroCarro cadastro = new CadastroCarro();
        cadastro.cadastrar(carro1, "Civic", "EXL", 2022, 95.0);
        cadastro.cadastrar(carro2, "Fusca", "1300", 1975, 45.0);

        int limiteDaVia = 60;

        ImpressoraCarro impressora = new ImpressoraCarro();
        impressora.imprimir(carro1, limiteDaVia);
        System.out.println("Multado? " + carro1.isMultado(limiteDaVia));
        System.out.println("---------------------");
        impressora.imprimir(carro2, limiteDaVia);
        System.out.println("Multado? " + carro2.isMultado(limiteDaVia));
    }
}

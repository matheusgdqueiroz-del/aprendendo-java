package exerciciosPOO.test;

import exerciciosPOO.dominio.CadastroCarro;
import exerciciosPOO.dominio.Carro;
import exerciciosPOO.dominio.ImpressoraCarro;

public class CadastroCarroTest42 {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        CadastroCarro cadastro = new CadastroCarro();
        cadastro.cadastrar(carro1, "Civic", "EXL", 2022, 80.0);
        cadastro.cadastrar(carro2, "Fusca", "1300", 1975, 40.0);

        ImpressoraCarro impressora = new ImpressoraCarro();
        impressora.imprime(carro1);
        System.out.println("---------------------");
        impressora.imprime(carro2);
    }
}

package exerciciosPOO.test;

import exerciciosPOO.dominio.CadastroProduto;
import exerciciosPOO.dominio.ImpressoraProduto;
import exerciciosPOO.dominio.Produto;

public class CadastroProdutoTest43 {
    public static void main(String[] args) {
        Produto produto1 = new Produto();
        Produto produto2 = new Produto();

        CadastroProduto cadastro = new CadastroProduto();
        cadastro.cadastrar(produto1, "Teclado", 150.0, 5);
        cadastro.cadastrar(produto2, "Mouse", 80.0, 10);

        ImpressoraProduto impressora = new ImpressoraProduto();
        impressora.imprime(produto1);
        System.out.println("---------------------");
        impressora.imprime(produto2);
    }
}

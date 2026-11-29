package exerciciosPOO.test;

import exerciciosPOO.dominio.ImpressoraProduto;
import exerciciosPOO.dominio.Produto;

public class ImpressoraProdutoTest33 {
    public static void main(String[] args) {
        Produto produto1 = new Produto();
        Produto produto2 = new Produto();

        produto1.nome = "Teclado";
        produto1.preco = 150.0;
        produto1.quantidade = 5;

        produto2.nome = "Mouse";
        produto2.preco = 80.0;
        produto2.quantidade = 10;

        ImpressoraProduto impressora = new ImpressoraProduto();
        impressora.imprime(produto1);
        System.out.println("---------------------");
        impressora.imprime(produto2);
    }
}

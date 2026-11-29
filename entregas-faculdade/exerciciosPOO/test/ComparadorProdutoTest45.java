package exerciciosPOO.test;

import exerciciosPOO.dominio.ComparadorProduto;
import exerciciosPOO.dominio.Produto;

public class ComparadorProdutoTest45 {
    public static void main(String[] args) {
        Produto produto1 = new Produto();
        Produto produto2 = new Produto();

        produto1.nome = "Notebook";
        produto1.preco = 3500.0;

        produto2.nome = "Monitor";
        produto2.preco = 900.0;

        ComparadorProduto comparador = new ComparadorProduto();
        Produto maisCaro = comparador.retornarProdutoMaisCaro(produto1, produto2);

        System.out.println("Produto mais caro: " + maisCaro.nome + " (R$ " + maisCaro.preco + ")");
    }
}

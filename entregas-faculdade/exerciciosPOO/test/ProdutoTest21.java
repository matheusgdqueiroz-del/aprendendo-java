package exerciciosPOO.test;

import exerciciosPOO.dominio.Produto;

public class ProdutoTest21 {
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.nome = "Headset";
        produto.preco = 100.0;

        double precoComDesconto = produto.aplicarDesconto(10);
        System.out.println("Preço original: R$ " + produto.preco);
        System.out.println("Preço com 10% de desconto: R$ " + precoComDesconto);
    }
}

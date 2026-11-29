package exerciciosPOO.test;

import exerciciosPOO.dominio.Produto;

public class ProdutoTest22 {
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.nome = "Headset";
        produto.preco = 100.0;

        double novoPreco = produto.aumentarPreco(20);
        System.out.println("Preço original: R$ " + produto.preco);
        System.out.println("Preço com 20% de aumento: R$ " + novoPreco);
    }
}

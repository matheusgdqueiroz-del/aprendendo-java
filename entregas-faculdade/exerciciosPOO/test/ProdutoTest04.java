package exerciciosPOO.test;

import exerciciosPOO.dominio.Produto;

public class ProdutoTest04 {
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.nome = "Teclado";
        produto.preco = 150.0;
        produto.quantidade = 5;

        System.out.println("Nome: " + produto.nome);
        System.out.println("Preço: " + produto.preco);
        System.out.println("Quantidade: " + produto.quantidade);
    }
}

package exerciciosPOO.test;

import exerciciosPOO.dominio.Produto;

public class ProdutoTest30 {
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.nome = "Mouse";
        produto.quantidade = 3;

        System.out.println("Estoque baixo (mínimo 5)? " + produto.estoqueBaixo(5));
        System.out.println("Estoque baixo (mínimo 2)? " + produto.estoqueBaixo(2));
    }
}

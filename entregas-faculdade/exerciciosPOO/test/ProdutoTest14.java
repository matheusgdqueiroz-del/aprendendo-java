package exerciciosPOO.test;

import exerciciosPOO.dominio.Produto;

public class ProdutoTest14 {
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.nome = "Monitor";
        produto.preco = 900.0;
        produto.quantidade = 4;

        System.out.println("Valor total em estoque: R$ " + produto.calcularValorTotal());
    }
}

package exerciciosPOO.test;

import exerciciosPOO.dominio.Produto;

public class ProdutoTest27 {
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.nome = "Teclado";
        produto.preco = 150.0;

        double valorFinal = produto.calcularFrete(25.0);
        System.out.println("Valor final com frete: R$ " + valorFinal);
    }
}

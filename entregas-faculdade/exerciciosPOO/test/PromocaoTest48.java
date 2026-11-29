package exerciciosPOO.test;

import exerciciosPOO.dominio.Produto;
import exerciciosPOO.dominio.Promocao;

public class PromocaoTest48 {
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.nome = "Headset";
        produto.preco = 200.0;

        System.out.println("Preço antes: R$ " + produto.preco);

        Promocao promocao = new Promocao();
        promocao.aplicarDesconto(produto, 15);

        System.out.println("Preço depois: R$ " + produto.preco);
    }
}

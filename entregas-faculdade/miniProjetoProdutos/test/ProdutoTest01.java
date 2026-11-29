package miniProjetoProdutos.test;

import miniProjetoProdutos.dominio.Produto;

public class ProdutoTest01 {
    public static void main(String[] args) {
        Produto produto01 = new Produto();
        Produto produto02 = new Produto();

        produto01.setNome("Teclado");
        produto01.setPreco(150.0);
        produto01.setQuantidade(5);

        produto02.setNome("Mouse");
        produto02.setPreco(80.0);
        produto02.setQuantidade(10);

        System.out.println("========== PRODUTO 01 ==========");
        System.out.println("Nome: " + produto01.getNome());
        System.out.println("Preço: R$ " + produto01.getPreco());
        System.out.println("Quantidade: " + produto01.getQuantidade());
        System.out.println("Valor do estoque: R$ " + produto01.calcularValorEstoque());

        System.out.println();

        System.out.println("========== PRODUTO 02 ==========");
        System.out.println("Nome: " + produto02.getNome());
        System.out.println("Preço: R$ " + produto02.getPreco());
        System.out.println("Quantidade: " + produto02.getQuantidade());
        System.out.println("Valor do estoque: R$ " + produto02.calcularValorEstoque());

        // Testando o encapsulamento: valores inválidos são rejeitados
        System.out.println();
        System.out.println("---- Testando validações ----");
        produto01.setPreco(-500);
        produto02.setQuantidade(-10);
        produto01.setNome("   ");
        System.out.println("Preço do produto 01 continua: R$ " + produto01.getPreco());
        System.out.println("Quantidade do produto 02 continua: " + produto02.getQuantidade());

        /*
         * Tentativa de acesso direto ao atributo privado:
         *
         * produto01.preco = 500;
         *
         * O Java não compila esse código: "preco has private access in Produto".
         * Os atributos são private, então só podem ser acessados dentro da própria
         * classe. Quem está de fora precisa passar pelos métodos set/get, que
         * validam os dados. Isso é o encapsulamento: protege o objeto de
         * receber valores inválidos.
         */

        // Desafio extra: adicionar estoque
        System.out.println();
        System.out.println("---- Desafio extra ----");
        System.out.println("Quantidade do Teclado antes: " + produto01.getQuantidade());
        produto01.adicionarEstoque(3);
        System.out.println("Quantidade do Teclado depois: " + produto01.getQuantidade());
    }
}

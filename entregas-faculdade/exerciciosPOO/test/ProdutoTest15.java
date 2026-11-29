package exerciciosPOO.test;

import exerciciosPOO.dominio.Produto;

public class ProdutoTest15 {
    public static void main(String[] args) {
        Produto notebook = new Produto();
        Produto mouse = new Produto();

        notebook.nome = "Notebook";
        notebook.preco = 3500.0;

        mouse.nome = "Mouse";
        mouse.preco = 80.0;

        System.out.println(notebook.nome + ": " + notebook.verificarCategoria());
        System.out.println(mouse.nome + ": " + mouse.verificarCategoria());
    }
}

package exerciciosPOO.test;

import exerciciosPOO.dominio.Livro;

public class LivroTest18 {
    public static void main(String[] args) {
        Livro livro1 = new Livro();
        Livro livro2 = new Livro();

        livro1.titulo = "Java: Como Programar";
        livro1.numeroPaginas = 1100;

        livro2.titulo = "O Pequeno Príncipe";
        livro2.numeroPaginas = 96;

        System.out.println(livro1.titulo + ": " + livro1.verificarTamanho());
        System.out.println(livro2.titulo + ": " + livro2.verificarTamanho());
    }
}

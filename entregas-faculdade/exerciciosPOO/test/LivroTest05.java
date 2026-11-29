package exerciciosPOO.test;

import exerciciosPOO.dominio.Livro;

public class LivroTest05 {
    public static void main(String[] args) {
        Livro livro1 = new Livro();
        Livro livro2 = new Livro();

        livro1.titulo = "Java: Como Programar";
        livro1.autor = "Paul Deitel";
        livro1.numeroPaginas = 1100;
        livro1.preco = 250.0;

        livro2.titulo = "Código Limpo";
        livro2.autor = "Robert C. Martin";
        livro2.numeroPaginas = 425;
        livro2.preco = 90.0;

        System.out.println(livro1.titulo + " - " + livro1.autor + " - " + livro1.numeroPaginas + " páginas - R$ " + livro1.preco);
        System.out.println(livro2.titulo + " - " + livro2.autor + " - " + livro2.numeroPaginas + " páginas - R$ " + livro2.preco);
    }
}

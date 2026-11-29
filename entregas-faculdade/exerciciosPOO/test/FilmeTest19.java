package exerciciosPOO.test;

import exerciciosPOO.dominio.Filme;

public class FilmeTest19 {
    public static void main(String[] args) {
        Filme filme = new Filme();
        filme.titulo = "O Senhor dos Anéis: O Retorno do Rei";
        filme.duracaoMinutos = 201;

        if (filme.isFilmeLongo()) {
            System.out.println(filme.titulo + " é um filme longo");
        } else {
            System.out.println(filme.titulo + " é um filme curto");
        }
    }
}

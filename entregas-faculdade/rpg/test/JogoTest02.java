package rpg.test;

import rpg.dominio.Heroi;
import rpg.dominio.Jogo;

// Exercício 10 — criando a classe Jogo
public class JogoTest02 {
    public static void main(String[] args) {
        Heroi arthur = new Heroi();
        arthur.nome = "Arthur";

        Jogo jogo = new Jogo();
        jogo.titulo = "RPG: A Jornada de Eldoria";
        jogo.heroi = arthur;
        jogo.emExecucao = false;

        System.out.println("Jogo: " + jogo.titulo);
        System.out.println("Personagem principal: " + jogo.heroi.nome);
    }
}

package rpg.test;

import java.util.Scanner;
import rpg.dominio.CadastroHeroi;
import rpg.dominio.Heroi;
import rpg.dominio.Jogo;

// Exercícios 1 e 50 — ponto de entrada do RPG: A Jornada de Eldoria
public class JogoTest01 {
    public static void main(String[] args) {
        System.out.println("Bem-vindo ao RPG: A Jornada de Eldoria!");
        System.out.println();

        Scanner scanner = new Scanner(System.in);

        Heroi heroi = new Heroi();
        CadastroHeroi cadastro = new CadastroHeroi();
        while (heroi.nome == null) {
            System.out.print("Informe o nome do seu herói: ");
            if (!scanner.hasNextLine()) {
                System.out.println();
                System.out.println("Nenhum nome informado. Encerrando.");
                return;
            }
            String nome = scanner.nextLine();
            cadastro.cadastrar(heroi, nome, 100, 12, 3);
        }

        Jogo jogo = new Jogo();
        jogo.titulo = "RPG: A Jornada de Eldoria";
        jogo.configurar(heroi, jogo.criarFasesPadrao());
        jogo.iniciar(scanner);

        scanner.close();
    }
}

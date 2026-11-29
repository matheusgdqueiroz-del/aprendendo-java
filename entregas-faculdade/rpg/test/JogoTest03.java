package rpg.test;

import java.io.ByteArrayInputStream;
import java.util.Scanner;
import rpg.dominio.CadastroHeroi;
import rpg.dominio.Fase;
import rpg.dominio.Heroi;
import rpg.dominio.Jogo;

// Exercícios 32 a 37, 39, 40 e 42 — fases, menu, leitura de opções, loja/inventário e avanço de fase
public class JogoTest03 {
    public static void main(String[] args) {
        Jogo jogo = new Jogo();
        jogo.titulo = "RPG: A Jornada de Eldoria";

        Heroi heroi = new Heroi();
        new CadastroHeroi().cadastrar(heroi, "Arthur", 100, 12, 3);

        // Exercícios 32 e 33 — fases em array e configuração do jogo
        Fase[] fases = jogo.criarFasesPadrao();
        jogo.configurar(heroi, fases);
        Verificador.verificar("O array possui 3 fases", jogo.fases.length == 3);
        Verificador.verificar("Fase 1: Floresta Sombria com Goblin",
                fases[0].nome.equals("Floresta Sombria") && fases[0].inimigo.nome.equals("Goblin"));
        Verificador.verificar("Fase 2: Caverna dos Ossos com Esqueleto",
                fases[1].nome.equals("Caverna dos Ossos") && fases[1].inimigo.nome.equals("Esqueleto"));
        Verificador.verificar("Fase 3: Castelo das Sombras com Guardião Sombrio",
                fases[2].nome.equals("Castelo das Sombras") && fases[2].inimigo.nome.equals("Guardião Sombrio"));
        Verificador.verificar("Jogo começa na primeira fase e em execução", jogo.faseAtual == 0 && jogo.emExecucao);

        // Exercícios 34 e 35 — boas-vindas e menu
        jogo.exibirBoasVindas();
        jogo.exibirMenu();
        System.out.println();

        // Exercícios 36 e 42 — leitura de opções com entradas inválidas
        Scanner entradaInvalida = entrada("abc\n@\n\n100\n");
        int opcao = jogo.lerOpcao(entradaInvalida);
        Verificador.verificar("abc, @ e linha vazia são ignorados; 100 é lido como número", opcao == 100);
        jogo.executarOpcao(opcao, entradaInvalida);
        Verificador.verificar("Opção 100 não encerra o jogo", jogo.emExecucao);
        Verificador.verificar("Entrada válida '1' é lida", jogo.lerOpcao(entrada("1\n")) == 1);
        Verificador.verificar("Fim da entrada equivale a sair (5)", jogo.lerOpcao(entrada("")) == 5);

        // Exercício 37 — laço principal
        Jogo jogo2 = novoJogo("Luna");
        jogo2.iniciar(entrada("1\nabc\n99\n5\n"));
        Verificador.verificar("Escolher sair encerra o laço principal", !jogo2.emExecucao);

        // Exercício 39 — loja e inventário
        Jogo jogo3 = novoJogo("Merlin");
        jogo3.iniciar(entrada("4\n1\n3\n9\n0\n3\n1\n0\n5\n"));
        Verificador.verificar("Poção comprada na loja (ouro 30 -> 20)", jogo3.heroi.ouro == 20);
        Verificador.verificar("Arma sem ouro suficiente não foi equipada", jogo3.heroi.inventario.armaEquipada == null);

        // Exercício 40 — avançar fase uma única vez e reconhecer o chefe final
        Jogo jogo4 = novoJogo("Rex");
        jogo4.avancarFase();
        Verificador.verificar("Sem vitória a fase não avança", jogo4.faseAtual == 0 && jogo4.heroi.ouro == 30);
        jogo4.fases[0].inimigo.vida = 0;
        jogo4.avancarFase();
        Verificador.verificar("Vitória: recompensa entregue e fase 1 concluída",
                jogo4.heroi.ouro == 50 && jogo4.heroi.experiencia == 50 && jogo4.fases[0].concluida);
        Verificador.verificar("Avançou para a fase 2", jogo4.faseAtual == 1);
        jogo4.faseAtual = 0;
        jogo4.avancarFase();
        Verificador.verificar("Fase concluída não concede recompensa repetida",
                jogo4.heroi.ouro == 50 && jogo4.heroi.experiencia == 50);

        jogo4.faseAtual = 2;
        jogo4.fases[2].inimigo.vida = 0;
        jogo4.avancarFase();
        Verificador.verificar("Vencer a terceira fase derrota o chefe final", jogo4.chefeDerrotado && !jogo4.emExecucao);

        Verificador.resumo();
    }

    private static Jogo novoJogo(String nomeHeroi) {
        Jogo jogo = new Jogo();
        jogo.titulo = "RPG: A Jornada de Eldoria";
        Heroi heroi = new Heroi();
        new CadastroHeroi().cadastrar(heroi, nomeHeroi, 100, 12, 3);
        jogo.configurar(heroi, jogo.criarFasesPadrao());
        return jogo;
    }

    private static Scanner entrada(String texto) {
        return new Scanner(new ByteArrayInputStream(texto.getBytes()));
    }
}

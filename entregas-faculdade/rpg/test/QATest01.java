package rpg.test;

import java.io.ByteArrayInputStream;
import java.util.Scanner;
import rpg.dominio.Arma;
import rpg.dominio.Batalha;
import rpg.dominio.CadastroHeroi;
import rpg.dominio.CadastroMonstro;
import rpg.dominio.Heroi;
import rpg.dominio.ImpressoraRPG;
import rpg.dominio.Jogo;
import rpg.dominio.Loja;
import rpg.dominio.Monstro;

// Exercício 49 — bateria de testes de QA executada de forma automática.
// O relatório documentado está em entregas-faculdade/rpg/RELATORIO_QA.md.
public class QATest01 {

    static int aprovados = 0;
    static int reprovados = 0;

    public static void main(String[] args) {
        System.out.println("===== RELATÓRIO DE QA - RPG: A JORNADA DE ELDORIA =====");

        // QA-001 Cadastro do herói
        Heroi h1 = novoHeroi("Arthur");
        registrar("QA-001", "Cadastro do herói", "Nome Arthur, vida 100, ataque 12, defesa 3",
                "Herói criado com nível 1, ouro 30 e 2 poções",
                "nível " + h1.nivel + ", ouro " + h1.ouro + ", poções " + h1.inventario.quantidadePocoes,
                h1.nivel == 1 && h1.ouro == 30 && h1.inventario.quantidadePocoes == 2);

        // QA-002 Compra de poção
        Heroi h2 = novoHeroi("Luna");
        boolean comprouPocao = new Loja().comprarPocao(h2, new Jogo().pocaoPequena);
        registrar("QA-002", "Compra de poção", "Herói com 30 de ouro compra Poção Pequena (10)",
                "Ouro 20 e 3 poções",
                "ouro " + h2.ouro + ", poções " + h2.inventario.quantidadePocoes,
                comprouPocao && h2.ouro == 20 && h2.inventario.quantidadePocoes == 3);

        // QA-003 Compra de arma
        Heroi h3 = novoHeroi("Merlin");
        h3.ouro = 100;
        boolean comprouArma = new Loja().comprarArma(h3, new Jogo().espadaFerro);
        registrar("QA-003", "Compra de arma", "Herói com 100 de ouro compra Espada de Ferro (80)",
                "Ouro 20 e ataque total 20",
                "ouro " + h3.ouro + ", ataque " + h3.calcularAtaqueTotal(),
                comprouArma && h3.ouro == 20 && h3.calcularAtaqueTotal() == 20);

        // QA-004 Uso de poção
        Heroi h4 = novoHeroi("Rex");
        h4.vida = 50;
        boolean usou = h4.usarPocao(new Jogo().pocaoPequena);
        registrar("QA-004", "Uso de poção", "Herói com 50/100 de vida usa Poção Pequena",
                "Vida 70 e 1 poção restante",
                "vida " + h4.vida + ", poções " + h4.inventario.quantidadePocoes,
                usou && h4.vida == 70 && h4.inventario.quantidadePocoes == 1);

        // QA-005 Vitória em batalha
        Heroi h5 = novoHeroi("Zed");
        Monstro goblin5 = novoMonstro("Goblin", 30, 6, 1, 20, 50);
        boolean venceu = new Batalha().iniciarBatalha(h5, goblin5, new Jogo().pocaoPequena, entrada("1\n1\n1\n"));
        registrar("QA-005", "Vitória em batalha", "Herói 100 de vida contra Goblin, ataca até vencer",
                "Batalha retorna true e o Goblin morre",
                "retorno " + venceu + ", vida do Goblin " + goblin5.vida,
                venceu && !goblin5.estaVivo());

        // QA-006 Derrota em batalha
        Heroi h6 = novoHeroi("Frágil");
        h6.vida = 2;
        Monstro goblin6 = novoMonstro("Goblin", 30, 6, 1, 20, 50);
        boolean derrota = new Batalha().iniciarBatalha(h6, goblin6, new Jogo().pocaoPequena, entrada("1\n1\n1\n"));
        registrar("QA-006", "Derrota em batalha", "Herói com 2 de vida contra Goblin",
                "Batalha retorna false e o herói morre sem vida negativa",
                "retorno " + derrota + ", vida do herói " + h6.vida,
                !derrota && h6.vida == 0);

        // QA-007 Fuga do combate
        Heroi h7 = novoHeroi("Fugitivo");
        Monstro goblin7 = novoMonstro("Goblin", 30, 6, 1, 20, 50);
        boolean fugiu = new Batalha().iniciarBatalha(h7, goblin7, new Jogo().pocaoPequena, entrada("3\n"));
        registrar("QA-007", "Fuga do combate", "Herói escolhe a opção 3 (Fugir)",
                "Retorna false, monstro vivo e sem recompensa",
                "retorno " + fugiu + ", ouro " + h7.ouro + ", exp " + h7.experiencia,
                !fugiu && goblin7.estaVivo() && h7.ouro == 30 && h7.experiencia == 0);

        // QA-008 Subida de nível
        Heroi h8 = novoHeroi("Evolui");
        h8.experiencia = 130;
        h8.verificarSubidaDeNivel();
        registrar("QA-008", "Subida de nível", "Herói com 130 de experiência",
                "Nível 2, ataque 15, vida máxima 110, experiência restante 30",
                "nível " + h8.nivel + ", ataque " + h8.ataque + ", vida máx " + h8.vidaMaxima + ", exp " + h8.experiencia,
                h8.nivel == 2 && h8.ataque == 15 && h8.vidaMaxima == 110 && h8.experiencia == 30);

        // QA-009 Entrada inválida no menu
        Jogo jogo9 = novoJogo("Teclado");
        Verificador.silenciar();
        try {
            jogo9.iniciar(entrada("abc\n@\n100\n-1\n5\n"));
        } finally {
            Verificador.restaurar();
        }
        registrar("QA-009", "Entrada inválida no menu", "Digitar abc, @, 100 e -1 no menu e depois 5",
                "O programa não encerra com erro; só sai ao escolher 5",
                "jogo encerrado normalmente: " + !jogo9.emExecucao,
                !jogo9.emExecucao && jogo9.heroi.estaVivo());

        // QA-010 Vitória contra o chefe final (partida completa com entradas simuladas)
        Jogo jogo10 = novoJogo("Campeão");
        String partida = "2\n1\n1\n1\n"            // Goblin
                + "2\n1\n1\n1\n1\n1\n"            // Esqueleto
                + "2\n1\n1\n1\n1\n1\n1\n1\n";     // Guardião Sombrio
        var buffer = Verificador.silenciar();
        try {
            jogo10.iniciar(entrada(partida));
        } finally {
            Verificador.restaurar();
        }
        String saida = buffer.toString(java.nio.charset.StandardCharsets.UTF_8);
        registrar("QA-010", "Vitória contra o chefe final", "Partida completa: Floresta, Caverna e Castelo",
                "chefeDerrotado = true e mensagem PARABÉNS, HERÓI!",
                "chefeDerrotado " + jogo10.chefeDerrotado + ", mensagem " + saida.contains("PARABÉNS, HERÓI!"),
                jogo10.chefeDerrotado && saida.contains("PARABÉNS, HERÓI!") && jogo10.heroi.estaVivo());

        // QA-011 Game over
        Jogo jogo11 = novoJogo("Condenado");
        jogo11.heroi.vida = 1;
        var buffer11 = Verificador.silenciar();
        try {
            jogo11.iniciar(entrada("2\n1\n1\n"));
        } finally {
            Verificador.restaurar();
        }
        registrar("QA-011", "Game over ao morrer", "Herói com 1 de vida ataca o Goblin e é derrotado",
                "Mensagem GAME OVER e jogo encerrado",
                "mensagem " + buffer11.toString(java.nio.charset.StandardCharsets.UTF_8).contains("GAME OVER"),
                buffer11.toString(java.nio.charset.StandardCharsets.UTF_8).contains("GAME OVER") && !jogo11.emExecucao);

        // QA-012 Recompensa não duplicada
        Heroi h12 = novoHeroi("Guloso");
        Monstro goblin12 = novoMonstro("Goblin", 30, 6, 1, 20, 50);
        goblin12.vida = 0;
        Batalha batalha = new Batalha();
        batalha.entregarRecompensa(h12, goblin12);
        batalha.entregarRecompensa(h12, goblin12);
        h12.receberRecompensa(goblin12);
        registrar("QA-012", "Recompensa única por vitória", "Pedir a recompensa do mesmo Goblin três vezes",
                "Ouro 50 e experiência 50 (apenas uma vez)",
                "ouro " + h12.ouro + ", exp " + h12.experiencia,
                h12.ouro == 50 && h12.experiencia == 50);

        // QA-013 Compra sem ouro
        Heroi h13 = novoHeroi("Pobre");
        h13.ouro = 5;
        boolean comprou = new Loja().comprarArma(h13, new Jogo().espadaFerro);
        registrar("QA-013", "Compra sem ouro suficiente", "Herói com 5 de ouro tenta comprar Espada de Ferro",
                "Compra recusada, ouro continua 5 (nunca negativo)",
                "retorno " + comprou + ", ouro " + h13.ouro,
                !comprou && h13.ouro == 5);

        // QA-014 Inventário sem arma
        Heroi h14 = novoHeroi("Desarmado");
        var buffer14 = Verificador.silenciar();
        boolean semErro = true;
        try {
            new ImpressoraRPG().imprimirInventario(h14);
        } catch (NullPointerException e) {
            semErro = false;
        } finally {
            Verificador.restaurar();
        }
        registrar("QA-014", "Inventário sem arma equipada", "Imprimir inventário de herói sem arma",
                "Mostra 'Nenhuma arma equipada' sem NullPointerException",
                "sem erro " + semErro + ", texto " + buffer14.toString(java.nio.charset.StandardCharsets.UTF_8).contains("Nenhuma arma equipada"),
                semErro && buffer14.toString(java.nio.charset.StandardCharsets.UTF_8).contains("Nenhuma arma equipada"));

        System.out.println();
        System.out.println("Casos aprovados: " + aprovados + " | reprovados: " + reprovados);
    }

    private static void registrar(String id, String funcionalidade, String entrada, String esperado,
                                  String obtido, boolean ok) {
        if (ok) {
            aprovados++;
        } else {
            reprovados++;
        }
        System.out.println();
        System.out.println("Identificação do teste: " + id);
        System.out.println("Funcionalidade: " + funcionalidade);
        System.out.println("Entrada: " + entrada);
        System.out.println("Resultado esperado: " + esperado);
        System.out.println("Resultado obtido: " + obtido);
        System.out.println("Status: " + (ok ? "Aprovado" : "Reprovado"));
    }

    private static Scanner entrada(String texto) {
        return new Scanner(new ByteArrayInputStream(texto.getBytes()));
    }

    private static Heroi novoHeroi(String nome) {
        Heroi heroi = new Heroi();
        new CadastroHeroi().cadastrar(heroi, nome, 100, 12, 3);
        return heroi;
    }

    private static Monstro novoMonstro(String nome, int vida, int ataque, int defesa, int ouro, int exp) {
        Monstro monstro = new Monstro();
        new CadastroMonstro().cadastrar(monstro, nome, vida, ataque, defesa, ouro, exp);
        return monstro;
    }

    private static Jogo novoJogo(String nomeHeroi) {
        Jogo jogo = new Jogo();
        jogo.titulo = "RPG: A Jornada de Eldoria";
        jogo.configurar(novoHeroi(nomeHeroi), jogo.criarFasesPadrao());
        return jogo;
    }
}

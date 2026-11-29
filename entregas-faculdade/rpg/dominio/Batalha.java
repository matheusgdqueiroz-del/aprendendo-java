package rpg.dominio;

import java.util.Scanner;

public class Batalha {

    public void atacarComHeroi(Heroi heroi, Monstro monstro) {
        if (heroi == null || monstro == null) {
            System.out.println("Ataque cancelado: personagem inexistente.");
            return;
        }
        if (!heroi.estaVivo() || !monstro.estaVivo()) {
            System.out.println("Ataque cancelado: um dos personagens já foi derrotado.");
            return;
        }
        int dano = heroi.calcularDano(monstro.defesa);
        monstro.receberDano(dano);
        System.out.println(heroi.nome + " atacou " + monstro.nome + " e causou " + dano + " de dano.");
    }

    public void atacarComMonstro(Monstro monstro, Heroi heroi) {
        if (heroi == null || monstro == null) {
            System.out.println("Ataque cancelado: personagem inexistente.");
            return;
        }
        if (!heroi.estaVivo() || !monstro.estaVivo()) {
            System.out.println("Ataque cancelado: um dos personagens já foi derrotado.");
            return;
        }
        int dano = monstro.calcularDano(heroi.defesa);
        heroi.receberDano(dano);
        System.out.println(monstro.nome + " atacou " + heroi.nome + " e causou " + dano + " de dano.");
    }

    public void executarTurno(Heroi heroi, Monstro monstro) {
        atacarComHeroi(heroi, monstro);
        if (monstro.estaVivo()) {
            atacarComMonstro(monstro, heroi);
        }
        System.out.println("Vida de " + heroi.nome + ": " + heroi.vida
                + " | Vida de " + monstro.nome + ": " + monstro.vida);
    }

    // Entrega ouro e experiência somente se o herói venceu e apenas uma vez por vitória.
    public boolean entregarRecompensa(Heroi heroi, Monstro monstro) {
        if (heroi == null || monstro == null) {
            return false;
        }
        if (!heroi.estaVivo() || monstro.estaVivo() || monstro.recompensaEntregue) {
            return false;
        }
        heroi.receberRecompensa(monstro);
        System.out.println("Recompensa: +" + monstro.ouroRecompensa + " de ouro e +"
                + monstro.experienciaRecompensa + " de experiência.");
        return true;
    }

    public boolean iniciarBatalha(Heroi heroi, Monstro monstro, Pocao pocao, Scanner scanner) {
        System.out.println();
        System.out.println("*** Batalha: " + heroi.nome + " contra " + monstro.nome + " ***");

        while (heroi.estaVivo() && monstro.estaVivo()) {
            System.out.println();
            System.out.println(heroi.nome + " - Vida: " + heroi.vida + "/" + heroi.vidaMaxima
                    + " | " + monstro.nome + " - Vida: " + monstro.vida);
            System.out.println("1 - Atacar");
            System.out.println("2 - Usar poção");
            System.out.println("3 - Fugir");
            System.out.print("Escolha uma ação: ");

            int acao = lerAcao(scanner);

            if (acao == 1) {
                atacarComHeroi(heroi, monstro);
                if (monstro.estaVivo()) {
                    atacarComMonstro(monstro, heroi);
                }
            } else if (acao == 2) {
                if (heroi.usarPocao(pocao)) {
                    System.out.println(heroi.nome + " usou " + pocao.nome + " e agora tem " + heroi.vida + " de vida.");
                    if (monstro.estaVivo()) {
                        atacarComMonstro(monstro, heroi);
                    }
                } else {
                    System.out.println("Não foi possível usar a poção (sem poções ou vida já completa).");
                }
            } else if (acao == 3) {
                System.out.println(heroi.nome + " fugiu da batalha!");
                return false;
            } else {
                System.out.println("Ação inválida. Escolha 1, 2 ou 3.");
            }
        }

        boolean venceu = heroi.estaVivo() && !monstro.estaVivo();
        if (venceu) {
            System.out.println(monstro.nome + " foi derrotado!");
        } else {
            System.out.println(heroi.nome + " foi derrotado por " + monstro.nome + "...");
        }
        return venceu;
    }

    // Lê a ação escolhida. Entrada inválida (texto) devolve 0, tratada como ação inválida.
    // Fim da entrada (sem mais linhas) é tratado como fuga para o programa não travar.
    private int lerAcao(Scanner scanner) {
        if (!scanner.hasNextLine()) {
            return 3;
        }
        String linha = scanner.nextLine().trim();
        try {
            return Integer.parseInt(linha);
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida: \"" + linha + "\" não é um número.");
            return 0;
        }
    }
}

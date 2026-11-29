package rpg.test;

import java.io.ByteArrayInputStream;
import java.util.Scanner;
import rpg.dominio.Batalha;
import rpg.dominio.CadastroHeroi;
import rpg.dominio.CadastroMonstro;
import rpg.dominio.Heroi;
import rpg.dominio.Monstro;
import rpg.dominio.Pocao;

// Exercícios 24, 25, 26, 30 e 38 — ataque, contra-ataque, turnos, recompensa e batalha interativa
public class BatalhaTest02 {

    public static void main(String[] args) {
        Batalha batalha = new Batalha();

        // Exercício 24 — primeiro ataque
        Heroi heroi = novoHeroi("Arthur");
        Monstro goblin = novoGoblin();
        batalha.atacarComHeroi(heroi, goblin);
        System.out.println("Vida restante do Goblin: " + goblin.vida);
        Verificador.verificar("Ataque do herói (12 - 1 = 11) deixa o Goblin com 19", goblin.vida == 19);

        // Exercício 25 — contra-ataque
        batalha.atacarComMonstro(goblin, heroi);
        Verificador.verificar("Contra-ataque (6 - 3 = 3) deixa o herói com 97", heroi.vida == 97);

        // Exercício 26 — turnos até alguém ser derrotado
        Heroi heroi2 = novoHeroi("Luna");
        Monstro esqueleto = novoEsqueleto();
        int turnos = 0;
        while (heroi2.estaVivo() && esqueleto.estaVivo()) {
            batalha.executarTurno(heroi2, esqueleto);
            turnos++;
        }
        Verificador.verificar("Esqueleto foi derrotado em 5 turnos", !esqueleto.estaVivo() && turnos == 5);
        batalha.atacarComMonstro(esqueleto, heroi2);
        Verificador.verificar("Monstro morto não ataca", heroi2.vida == 100 - 4 * 6);

        // Exercício 30 — recompensa só após a vitória e uma única vez
        Heroi heroi3 = novoHeroi("Merlin");
        Monstro goblin3 = novoGoblin();
        Verificador.verificar("Sem vitória não há recompensa", !batalha.entregarRecompensa(heroi3, goblin3));
        Verificador.verificar("Ouro continua 30 antes da vitória", heroi3.ouro == 30);
        while (goblin3.estaVivo()) {
            batalha.executarTurno(heroi3, goblin3);
        }
        Verificador.verificar("Com vitória a recompensa é entregue", batalha.entregarRecompensa(heroi3, goblin3));
        Verificador.verificar("Ouro 30 + 20 = 50 e experiência 50", heroi3.ouro == 50 && heroi3.experiencia == 50);
        Verificador.verificar("A recompensa não é entregue duas vezes", !batalha.entregarRecompensa(heroi3, goblin3));
        heroi3.receberRecompensa(goblin3);
        Verificador.verificar("Chamar receberRecompensa de novo não duplica", heroi3.ouro == 50 && heroi3.experiencia == 50);

        // Exercício 38 — batalha interativa (entradas simuladas)
        Pocao pocao = new Pocao();
        pocao.nome = "Poção Pequena";
        pocao.pontosCura = 20;
        pocao.preco = 10;

        Heroi heroi4 = novoHeroi("Rex");
        Monstro goblin4 = novoGoblin();
        boolean venceu = batalha.iniciarBatalha(heroi4, goblin4, pocao, entrada("1\n1\n1\n"));
        Verificador.verificar("Atacando 3 vezes o herói vence (retorna true)", venceu && !goblin4.estaVivo());

        Heroi heroi5 = novoHeroi("Fugitivo");
        Monstro goblin5 = novoGoblin();
        boolean fugiu = batalha.iniciarBatalha(heroi5, goblin5, pocao, entrada("3\n"));
        Verificador.verificar("Fugir retorna false e o monstro segue vivo", !fugiu && goblin5.estaVivo());
        Verificador.verificar("Fugir não dá recompensa", heroi5.ouro == 30 && heroi5.experiencia == 0);

        Heroi heroi6 = novoHeroi("Frágil");
        heroi6.vida = 2;
        Monstro goblin6 = novoGoblin();
        boolean derrota = batalha.iniciarBatalha(heroi6, goblin6, pocao, entrada("1\n1\n1\n"));
        Verificador.verificar("Herói derrotado retorna false", !derrota && !heroi6.estaVivo());

        Heroi heroi7 = novoHeroi("Curado");
        heroi7.vida = 50;
        Monstro goblin7 = novoGoblin();
        batalha.iniciarBatalha(heroi7, goblin7, pocao, entrada("2\n3\n"));
        Verificador.verificar("Usar poção cura 20 e o monstro contra-ataca (3)", heroi7.vida == 50 + 20 - 3);

        Heroi heroi8 = novoHeroi("Cheio");
        Monstro goblin8 = novoGoblin();
        batalha.iniciarBatalha(heroi8, goblin8, pocao, entrada("2\nabc\n9\n3\n"));
        Verificador.verificar("Poção com vida cheia e entradas inválidas não geram contra-ataque", heroi8.vida == 100);

        Verificador.resumo();
    }

    private static Scanner entrada(String texto) {
        return new Scanner(new ByteArrayInputStream(texto.getBytes()));
    }

    private static Heroi novoHeroi(String nome) {
        Heroi heroi = new Heroi();
        new CadastroHeroi().cadastrar(heroi, nome, 100, 12, 3);
        return heroi;
    }

    private static Monstro novoGoblin() {
        Monstro monstro = new Monstro();
        new CadastroMonstro().cadastrar(monstro, "Goblin", 30, 6, 1, 20, 50);
        return monstro;
    }

    private static Monstro novoEsqueleto() {
        Monstro monstro = new Monstro();
        new CadastroMonstro().cadastrar(monstro, "Esqueleto", 45, 9, 2, 40, 80);
        return monstro;
    }
}

package rpg.test;

import rpg.dominio.Batalha;
import rpg.dominio.CadastroHeroi;
import rpg.dominio.CadastroMonstro;
import rpg.dominio.Heroi;
import rpg.dominio.Monstro;

// Exercício 47 — limites do combate
public class BatalhaTest01 {
    public static void main(String[] args) {
        Batalha batalha = new Batalha();

        // 100 x 30: batalha normal
        Heroi h1 = heroi(100);
        Monstro m1 = monstro(30);
        while (h1.estaVivo() && m1.estaVivo()) {
            batalha.executarTurno(h1, m1);
        }
        Verificador.verificar("100 x 30: batalha normal, herói vence", h1.estaVivo() && !m1.estaVivo());

        // 1 x 30: herói pode ser derrotado
        Heroi h2 = heroi(1);
        Monstro m2 = monstro(30);
        while (h2.estaVivo() && m2.estaVivo()) {
            batalha.executarTurno(h2, m2);
        }
        Verificador.verificar("1 x 30: herói é derrotado", !h2.estaVivo());
        Verificador.verificar("A vida do herói nunca fica abaixo de zero", h2.vida == 0);

        // 100 x 1: monstro pode ser derrotado
        Heroi h3 = heroi(100);
        Monstro m3 = monstro(1);
        batalha.executarTurno(h3, m3);
        Verificador.verificar("100 x 1: monstro é derrotado em um turno", !m3.estaVivo() && m3.vida == 0);
        Verificador.verificar("Monstro derrotado não contra-ataca", h3.vida == 100);

        // 0 x 30: herói não pode atacar
        Heroi h4 = heroi(100);
        h4.vida = 0;
        Monstro m4 = monstro(30);
        batalha.atacarComHeroi(h4, m4);
        Verificador.verificar("0 x 30: herói morto não ataca", m4.vida == 30);

        // 100 x 0: monstro não pode atacar
        Heroi h5 = heroi(100);
        Monstro m5 = monstro(30);
        m5.vida = 0;
        batalha.atacarComMonstro(m5, h5);
        Verificador.verificar("100 x 0: monstro morto não ataca", h5.vida == 100);

        // O dano nunca é negativo
        Heroi fraco = heroi(100);
        fraco.ataque = 0;
        Monstro blindado = monstro(30);
        blindado.defesa = 999;
        Verificador.verificar("Dano do herói nunca é negativo (mínimo 1)", fraco.calcularDano(blindado.defesa) == 1);
        Heroi tanque = heroi(100);
        tanque.defesa = 999;
        Verificador.verificar("Dano do monstro nunca é negativo (mínimo 1)", monstro(30).calcularDano(tanque.defesa) == 1);

        Verificador.resumo();
    }

    private static Heroi heroi(int vida) {
        Heroi heroi = new Heroi();
        new CadastroHeroi().cadastrar(heroi, "Arthur", 100, 12, 3);
        heroi.vida = vida;
        return heroi;
    }

    private static Monstro monstro(int vida) {
        Monstro monstro = new Monstro();
        new CadastroMonstro().cadastrar(monstro, "Goblin", vida, 6, 1, 20, 50);
        return monstro;
    }
}

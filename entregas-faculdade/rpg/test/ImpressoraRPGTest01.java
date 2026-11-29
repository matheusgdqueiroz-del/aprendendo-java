package rpg.test;

import rpg.dominio.CadastroHeroi;
import rpg.dominio.CadastroMonstro;
import rpg.dominio.Heroi;
import rpg.dominio.ImpressoraRPG;
import rpg.dominio.Monstro;

// Exercício 21 — a mesma impressora para vários objetos
public class ImpressoraRPGTest01 {
    public static void main(String[] args) {
        CadastroHeroi cadastroHeroi = new CadastroHeroi();
        CadastroMonstro cadastroMonstro = new CadastroMonstro();

        Heroi arthur = new Heroi();
        Heroi luna = new Heroi();
        cadastroHeroi.cadastrar(arthur, "Arthur", 100, 15, 5);
        cadastroHeroi.cadastrar(luna, "Luna", 80, 20, 3);

        Monstro goblin = new Monstro();
        Monstro esqueleto = new Monstro();
        cadastroMonstro.cadastrar(goblin, "Goblin", 30, 6, 1, 20, 50);
        cadastroMonstro.cadastrar(esqueleto, "Esqueleto", 45, 9, 2, 40, 80);

        ImpressoraRPG impressora = new ImpressoraRPG();
        impressora.imprimirHeroi(arthur);
        impressora.imprimirHeroi(luna);
        impressora.imprimirMonstro(goblin);
        impressora.imprimirMonstro(esqueleto);
    }
}

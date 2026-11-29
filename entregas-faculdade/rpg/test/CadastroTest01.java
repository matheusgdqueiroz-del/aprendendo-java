package rpg.test;

import rpg.dominio.CadastroHeroi;
import rpg.dominio.CadastroMonstro;
import rpg.dominio.Heroi;
import rpg.dominio.Monstro;

// Exercícios 22, 23 e 43 — cadastros e validações
public class CadastroTest01 {
    public static void main(String[] args) {
        CadastroHeroi cadastroHeroi = new CadastroHeroi();

        // Exercício 22 — cadastrar dois heróis com o mesmo método
        Heroi arthur = new Heroi();
        Heroi luna = new Heroi();
        cadastroHeroi.cadastrar(arthur, "Arthur", 100, 15, 5);
        cadastroHeroi.cadastrar(luna, "Luna", 80, 20, 3);

        Verificador.verificar("Arthur: vida atual igual à máxima", arthur.vida == 100 && arthur.vidaMaxima == 100);
        Verificador.verificar("Arthur: nível 1, experiência 0, ouro 30",
                arthur.nivel == 1 && arthur.experiencia == 0 && arthur.ouro == 30);
        Verificador.verificar("Arthur: inventário com duas poções",
                arthur.inventario != null && arthur.inventario.quantidadePocoes == 2);
        Verificador.verificar("Luna foi cadastrada com dados próprios", luna.nome.equals("Luna") && luna.ataque == 20);

        // Exercício 23 — monstros
        CadastroMonstro cadastroMonstro = new CadastroMonstro();
        Monstro goblin = new Monstro();
        Monstro esqueleto = new Monstro();
        Monstro guardiao = new Monstro();
        cadastroMonstro.cadastrar(goblin, "Goblin", 30, 6, 1, 20, 50);
        cadastroMonstro.cadastrar(esqueleto, "Esqueleto", 45, 9, 2, 40, 80);
        cadastroMonstro.cadastrar(guardiao, "Guardião Sombrio", 75, 12, 3, 100, 200);
        Verificador.verificar("Goblin cadastrado", goblin.nome.equals("Goblin") && goblin.vida == 30);
        Verificador.verificar("Esqueleto cadastrado", esqueleto.ataque == 9 && esqueleto.experienciaRecompensa == 80);
        Verificador.verificar("Guardião cadastrado", guardiao.vida == 75 && guardiao.ouroRecompensa == 100);

        // Exercício 43 — entradas inválidas não devem cadastrar
        Heroi invalido1 = new Heroi();
        cadastroHeroi.cadastrar(invalido1, "", 100, 10, 5);
        Verificador.verificar("Nome vazio é rejeitado", invalido1.nome == null);

        Heroi invalido2 = new Heroi();
        cadastroHeroi.cadastrar(invalido2, "   ", 100, 10, 5);
        Verificador.verificar("Nome só com espaços é rejeitado", invalido2.nome == null);

        Heroi invalido3 = new Heroi();
        cadastroHeroi.cadastrar(invalido3, "Zed", 0, 10, 5);
        Verificador.verificar("Vida máxima zero é rejeitada", invalido3.nome == null);

        Heroi invalido4 = new Heroi();
        cadastroHeroi.cadastrar(invalido4, "Zed", 100, -1, 5);
        Verificador.verificar("Ataque negativo é rejeitado", invalido4.nome == null);

        Heroi invalido5 = new Heroi();
        cadastroHeroi.cadastrar(invalido5, "Zed", 100, 10, -1);
        Verificador.verificar("Defesa negativa é rejeitada", invalido5.nome == null);

        Heroi invalido6 = new Heroi();
        cadastroHeroi.cadastrar(invalido6, null, 100, 10, 5);
        Verificador.verificar("Nome nulo é rejeitado", invalido6.nome == null);

        Verificador.resumo();
    }
}

package rpg.test;

import rpg.dominio.CadastroHeroi;
import rpg.dominio.Heroi;
import rpg.dominio.Pocao;

// Exercícios 27 e 44 — sistema de poções
public class PocaoTest02 {
    public static void main(String[] args) {
        Pocao pequena = new Pocao();
        pequena.nome = "Poção Pequena";
        pequena.pontosCura = 20;
        pequena.preco = 10;

        // Herói ferido com poção disponível
        Heroi ferido = novoHeroi();
        ferido.vida = 50;
        boolean usou = ferido.usarPocao(pequena);
        Verificador.verificar("Herói ferido com poção recupera vida (50 -> 70)", usou && ferido.vida == 70);
        Verificador.verificar("A poção usada foi descontada (2 -> 1)", ferido.inventario.quantidadePocoes == 1);

        // Herói com vida completa
        Heroi completo = novoHeroi();
        Verificador.verificar("Vida completa: não consome poção",
                !completo.usarPocao(pequena) && completo.inventario.quantidadePocoes == 2);

        // Inventário com zero poções
        Heroi semPocao = novoHeroi();
        semPocao.vida = 40;
        semPocao.inventario.quantidadePocoes = 0;
        Verificador.verificar("Sem poções não consegue usar", !semPocao.usarPocao(pequena) && semPocao.vida == 40);

        // Cura maior que a vida faltante
        Heroi quaseCheio = novoHeroi();
        quaseCheio.vida = 95;
        quaseCheio.usarPocao(pequena);
        Verificador.verificar("Cura maior que a vida faltante respeita a vida máxima", quaseCheio.vida == 100);

        // Cura inválida
        Pocao invalida = new Pocao();
        invalida.nome = "Poção Estragada";
        invalida.pontosCura = -30;
        Heroi alvo = novoHeroi();
        alvo.vida = 60;
        alvo.usarPocao(invalida);
        Verificador.verificar("Cura inválida não altera a vida", alvo.vida == 60);

        // Casos extras de robustez
        Verificador.verificar("Poção nula não quebra o programa", !novoHeroi().usarPocao(null));
        Heroi semInventario = new Heroi();
        semInventario.vida = 10;
        semInventario.vidaMaxima = 100;
        Verificador.verificar("Herói sem inventário não usa poção", !semInventario.usarPocao(pequena));

        Verificador.resumo();
    }

    private static Heroi novoHeroi() {
        Heroi heroi = new Heroi();
        new CadastroHeroi().cadastrar(heroi, "Arthur", 100, 12, 3);
        return heroi;
    }
}

package rpg.test;

import rpg.dominio.Arma;
import rpg.dominio.Heroi;
import rpg.dominio.Inventario;

// Exercício 8 — criando o inventário
public class InventarioTest01 {
    public static void main(String[] args) {
        Heroi heroi = new Heroi();
        heroi.nome = "Arthur";

        Arma espadaFerro = new Arma();
        espadaFerro.nome = "Espada de Ferro";
        espadaFerro.bonusAtaque = 8;
        espadaFerro.preco = 150;

        Inventario inventario = new Inventario();
        inventario.armaEquipada = espadaFerro;
        inventario.quantidadePocoes = 3;

        heroi.inventario = inventario;

        System.out.println("Herói: " + heroi.nome);
        System.out.println("Arma equipada: " + heroi.inventario.armaEquipada.nome);
        System.out.println("Quantidade de poções: " + heroi.inventario.quantidadePocoes);
    }
}

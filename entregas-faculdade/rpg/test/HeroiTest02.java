package rpg.test;

import rpg.dominio.Arma;
import rpg.dominio.Heroi;
import rpg.dominio.Inventario;

// Exercícios 11, 13, 14, 16, 18 e 19 — métodos do herói
public class HeroiTest02 {
    public static void main(String[] args) {
        Heroi vivo = new Heroi();
        vivo.nome = "Arthur";
        vivo.vida = 100;
        vivo.vidaMaxima = 100;
        vivo.ataque = 15;
        vivo.defesa = 5;
        vivo.nivel = 1;

        Heroi morto = new Heroi();
        morto.nome = "Luna";
        morto.vida = 0;

        // Exercício 11 — estaVivo
        Verificador.verificar("Herói com 100 de vida está vivo", vivo.estaVivo());
        Verificador.verificar("Herói com 0 de vida não está vivo", !morto.estaVivo());

        // Exercício 13 — ataque total
        Verificador.verificar("Sem arma, ataque total = ataque básico (15)", vivo.calcularAtaqueTotal() == 15);
        Arma espada = new Arma();
        espada.nome = "Espada de Ferro";
        espada.bonusAtaque = 8;
        vivo.inventario = new Inventario();
        Verificador.verificar("Inventário sem arma equipada mantém ataque 15", vivo.calcularAtaqueTotal() == 15);
        vivo.inventario.armaEquipada = espada;
        Verificador.verificar("Com Espada de Ferro, ataque total = 23", vivo.calcularAtaqueTotal() == 23);

        // Exercício 14 — dano
        Verificador.verificar("Ataque 23 contra defesa 3 causa 20", vivo.calcularDano(3) == 20);
        Verificador.verificar("Dano mínimo é 1 (defesa 100)", vivo.calcularDano(100) == 1);

        // Exercício 16 — receber dano
        System.out.println("Vida antes: " + vivo.vida);
        vivo.receberDano(30);
        System.out.println("Vida depois de 30 de dano: " + vivo.vida);
        Verificador.verificar("Vida caiu de 100 para 70", vivo.vida == 70);
        vivo.receberDano(-50);
        Verificador.verificar("Dano negativo é ignorado", vivo.vida == 70);
        vivo.receberDano(500);
        Verificador.verificar("A vida nunca fica abaixo de zero", vivo.vida == 0);

        // Exercício 18 — curar
        Heroi ferido = new Heroi();
        ferido.nome = "Ferido";
        ferido.vida = 90;
        ferido.vidaMaxima = 100;
        ferido.curar(20);
        Verificador.verificar("Cura de 20 com 90/100 resulta em 100", ferido.vida == 100);
        ferido.vida = 50;
        ferido.curar(-10);
        Verificador.verificar("Cura negativa não altera a vida", ferido.vida == 50);
        ferido.curar(10);
        Verificador.verificar("Cura de 10 com 50/100 resulta em 60", ferido.vida == 60);

        // Exercício 19 — resumo retornado como String
        Heroi resumido = new Heroi();
        resumido.nome = "Arthur";
        resumido.vida = 100;
        resumido.vidaMaxima = 100;
        resumido.ataque = 15;
        resumido.defesa = 5;
        resumido.nivel = 1;
        String resumo = resumido.gerarResumo();
        System.out.println(resumo);
        Verificador.verificar("Resumo contém o nome do herói", resumo.contains("Arthur"));

        Verificador.resumo();
    }
}

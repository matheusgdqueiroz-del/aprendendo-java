package rpg.test;

import rpg.dominio.Monstro;

// Exercícios 12, 15, 17 e 20 — métodos do monstro
public class MonstroTest02 {
    public static void main(String[] args) {
        Monstro goblin = new Monstro();
        goblin.nome = "Goblin";
        goblin.vida = 30;
        goblin.ataque = 6;
        goblin.defesa = 1;
        goblin.ouroRecompensa = 20;
        goblin.experienciaRecompensa = 50;

        Monstro esqueleto = new Monstro();
        esqueleto.nome = "Esqueleto";
        esqueleto.vida = 0;
        esqueleto.ataque = 9;
        esqueleto.defesa = 2;

        Monstro guardiao = new Monstro();
        guardiao.nome = "Guardião Sombrio";
        guardiao.vida = 75;
        guardiao.ataque = 12;
        guardiao.defesa = 3;

        // Exercício 12
        Verificador.verificar("Goblin com 30 de vida está vivo", goblin.estaVivo());
        Verificador.verificar("Esqueleto com 0 de vida não está vivo", !esqueleto.estaVivo());

        // Exercício 15
        Verificador.verificar("Goblin (ataque 6) contra defesa 1 causa 5", goblin.calcularDano(1) == 5);
        Verificador.verificar("Guardião (ataque 12) contra defesa 3 causa 9", guardiao.calcularDano(3) == 9);
        Verificador.verificar("Dano mínimo do monstro é 1", goblin.calcularDano(50) == 1);

        // Exercício 17 — aplicar ataques até a vida chegar a zero
        int ataques = 0;
        while (goblin.estaVivo()) {
            goblin.receberDano(10);
            ataques++;
        }
        Verificador.verificar("Goblin com 30 de vida morre após 3 ataques de 10", ataques == 3);
        Verificador.verificar("Vida do goblin chegou exatamente a zero", goblin.vida == 0);
        goblin.receberDano(-5);
        Verificador.verificar("Dano negativo é ignorado", goblin.vida == 0);

        // Exercício 20 — resumo
        String resumo = guardiao.gerarResumo();
        System.out.println(resumo);
        Verificador.verificar("Resumo contém o nome do monstro", resumo.contains("Guardião Sombrio"));

        Verificador.resumo();
    }
}

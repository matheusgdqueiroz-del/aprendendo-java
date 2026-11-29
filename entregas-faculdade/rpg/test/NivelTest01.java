package rpg.test;

import rpg.dominio.CadastroHeroi;
import rpg.dominio.Heroi;

// Exercícios 31 e 48 — evolução de nível
public class NivelTest01 {
    public static void main(String[] args) {
        // Experiência abaixo do necessário
        Heroi h1 = novoHeroi();
        h1.experiencia = 99;
        h1.verificarSubidaDeNivel();
        Verificador.verificar("Experiência 99 (abaixo de 100): continua no nível 1",
                h1.nivel == 1 && h1.experiencia == 99 && h1.ataque == 12 && h1.vidaMaxima == 100);

        // Experiência exatamente igual ao necessário
        Heroi h2 = novoHeroi();
        h2.vida = 40;
        h2.experiencia = 100;
        h2.verificarSubidaDeNivel();
        Verificador.verificar("Experiência 100: sobe para o nível 2", h2.nivel == 2);
        Verificador.verificar("Ataque +3 e vida máxima +10", h2.ataque == 15 && h2.vidaMaxima == 110);
        Verificador.verificar("Experiência restante 0", h2.experiencia == 0);
        Verificador.verificar("Vida recuperada ao máximo", h2.vida == 110);

        // Experiência suficiente para subir dois níveis (100 do nível 1 + 200 do nível 2 = 300)
        Heroi h3 = novoHeroi();
        h3.experiencia = 350;
        h3.verificarSubidaDeNivel();
        Verificador.verificar("Experiência 350: sobe dois níveis (nível 3)", h3.nivel == 3);
        Verificador.verificar("Ataque 12 + 6 = 18 e vida máxima 100 + 20 = 120", h3.ataque == 18 && h3.vidaMaxima == 120);
        Verificador.verificar("Experiência restante 50", h3.experiencia == 50);

        // Experiência zero
        Heroi h4 = novoHeroi();
        h4.verificarSubidaDeNivel();
        Verificador.verificar("Experiência zero: nada muda", h4.nivel == 1 && h4.experiencia == 0 && h4.ataque == 12);

        // Nível 2 precisa de 200 de experiência
        Heroi h5 = novoHeroi();
        h5.nivel = 2;
        h5.experiencia = 150;
        h5.verificarSubidaDeNivel();
        Verificador.verificar("Nível 2 com 150 de experiência não sobe (precisa de 200)", h5.nivel == 2);

        Verificador.resumo();
    }

    private static Heroi novoHeroi() {
        Heroi heroi = new Heroi();
        new CadastroHeroi().cadastrar(heroi, "Arthur", 100, 12, 3);
        return heroi;
    }
}

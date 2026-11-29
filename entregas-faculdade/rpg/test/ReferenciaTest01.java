package rpg.test;

import rpg.dominio.Batalha;
import rpg.dominio.CadastroHeroi;
import rpg.dominio.CadastroMonstro;
import rpg.dominio.Heroi;
import rpg.dominio.Monstro;

// Exercício 46 — referências de objetos e passagem de parâmetros
public class ReferenciaTest01 {
    public static void main(String[] args) {
        Heroi heroi = new Heroi();
        new CadastroHeroi().cadastrar(heroi, "Arthur", 100, 12, 3);

        Monstro monstro = new Monstro();
        new CadastroMonstro().cadastrar(monstro, "Goblin", 30, 6, 1, 20, 50);

        System.out.println("Vida do monstro antes: " + monstro.vida);
        new Batalha().atacarComHeroi(heroi, monstro);
        System.out.println("Vida do monstro depois: " + monstro.vida);
        Verificador.verificar("O objeto original foi alterado dentro do método da Batalha", monstro.vida == 19);

        // Duas variáveis apontando para o mesmo objeto
        Monstro outraReferencia = monstro;
        Verificador.verificar("As duas variáveis enxergam a mesma vida (19)",
                outraReferencia.vida == 19 && monstro.vida == 19);
        outraReferencia.receberDano(5);
        System.out.println("Vida vista por 'monstro': " + monstro.vida);
        System.out.println("Vida vista por 'outraReferencia': " + outraReferencia.vida);
        Verificador.verificar("Alterar por uma referência muda para a outra (14)",
                monstro.vida == 14 && outraReferencia == monstro);

        // Um objeto novo é independente
        Monstro copia = new Monstro();
        new CadastroMonstro().cadastrar(copia, "Goblin", 30, 6, 1, 20, 50);
        Verificador.verificar("Um objeto criado com new é independente", copia.vida == 30 && monstro.vida == 14);

        Verificador.resumo();
    }
}

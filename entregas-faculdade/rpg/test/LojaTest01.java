package rpg.test;

import rpg.dominio.Arma;
import rpg.dominio.CadastroHeroi;
import rpg.dominio.Heroi;
import rpg.dominio.Loja;
import rpg.dominio.Pocao;

// Exercícios 28, 29 e 45 — loja de poções e armas
public class LojaTest01 {
    public static void main(String[] args) {
        Loja loja = new Loja();

        Pocao pocao = new Pocao();
        pocao.nome = "Poção Pequena";
        pocao.pontosCura = 20;
        pocao.preco = 10;

        Arma espadaFerro = new Arma();
        espadaFerro.nome = "Espada de Ferro";
        espadaFerro.bonusAtaque = 8;
        espadaFerro.preco = 80;

        // Compra de poção com ouro suficiente
        Heroi heroi = novoHeroi();
        boolean comprou = loja.comprarPocao(heroi, pocao);
        Verificador.verificar("Compra de poção com ouro suficiente", comprou);
        Verificador.verificar("Ouro 30 - 10 = 20", heroi.ouro == 20);
        Verificador.verificar("Inventário atualizado: 2 -> 3 poções", heroi.inventario.quantidadePocoes == 3);

        // Ouro insuficiente
        Heroi pobre = novoHeroi();
        pobre.ouro = 5;
        Verificador.verificar("Compra com ouro insuficiente é recusada", !loja.comprarPocao(pobre, pocao));
        Verificador.verificar("Ouro e poções ficam intactos", pobre.ouro == 5 && pobre.inventario.quantidadePocoes == 2);

        // Preço inválido
        Pocao pocaoInvalida = new Pocao();
        pocaoInvalida.nome = "Poção Grátis";
        pocaoInvalida.pontosCura = 20;
        pocaoInvalida.preco = -50;
        Heroi cliente = novoHeroi();
        Verificador.verificar("Preço negativo é recusado", !loja.comprarPocao(cliente, pocaoInvalida));
        Verificador.verificar("Ouro não aumenta com preço inválido", cliente.ouro == 30);

        // Compra de arma e ataque
        Heroi guerreiro = novoHeroi();
        guerreiro.ouro = 100;
        int ataqueAntes = guerreiro.calcularAtaqueTotal();
        boolean comprouArma = loja.comprarArma(guerreiro, espadaFerro);
        Verificador.verificar("Compra de arma com ouro suficiente", comprouArma);
        Verificador.verificar("Ataque antes " + ataqueAntes + " e depois " + guerreiro.calcularAtaqueTotal(),
                guerreiro.calcularAtaqueTotal() == ataqueAntes + 8);
        Verificador.verificar("Ouro 100 - 80 = 20", guerreiro.ouro == 20);
        Verificador.verificar("Arma equipada no inventário", guerreiro.inventario.armaEquipada == espadaFerro);

        Heroi semOuro = novoHeroi();
        Verificador.verificar("Arma sem ouro suficiente é recusada", !loja.comprarArma(semOuro, espadaFerro));
        Verificador.verificar("Ataque não muda sem a compra", semOuro.calcularAtaqueTotal() == 12);

        // O ouro nunca fica negativo
        Heroi limite = novoHeroi();
        limite.ouro = 10;
        loja.comprarPocao(limite, pocao);
        Verificador.verificar("Ouro exatamente igual ao preço fica em zero", limite.ouro == 0);
        loja.comprarPocao(limite, pocao);
        Verificador.verificar("O ouro nunca fica negativo", limite.ouro >= 0);

        Verificador.verificar("Herói nulo não quebra a loja", !loja.comprarPocao(null, pocao));
        Verificador.verificar("Item nulo não quebra a loja", !loja.comprarArma(novoHeroi(), null));

        Verificador.resumo();
    }

    private static Heroi novoHeroi() {
        Heroi heroi = new Heroi();
        new CadastroHeroi().cadastrar(heroi, "Arthur", 100, 12, 3);
        return heroi;
    }
}

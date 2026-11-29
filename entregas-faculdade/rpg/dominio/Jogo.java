package rpg.dominio;

import java.util.Scanner;

public class Jogo {
    public String titulo;
    public Heroi heroi;
    public boolean emExecucao;
    public Fase[] fases;
    public int faseAtual;
    public boolean chefeDerrotado;

    public Pocao pocaoPequena;
    public Pocao pocaoGrande;
    public Arma espadaMadeira;
    public Arma espadaFerro;

    public Batalha batalha = new Batalha();
    public Loja loja = new Loja();
    public ImpressoraRPG impressora = new ImpressoraRPG();

    public Jogo() {
        pocaoPequena = new Pocao();
        pocaoPequena.nome = "Poção Pequena";
        pocaoPequena.pontosCura = 20;
        pocaoPequena.preco = 10;

        pocaoGrande = new Pocao();
        pocaoGrande.nome = "Poção Grande";
        pocaoGrande.pontosCura = 50;
        pocaoGrande.preco = 25;

        espadaMadeira = new Arma();
        espadaMadeira.nome = "Espada de Madeira";
        espadaMadeira.bonusAtaque = 2;
        espadaMadeira.preco = 30;

        espadaFerro = new Arma();
        espadaFerro.nome = "Espada de Ferro";
        espadaFerro.bonusAtaque = 8;
        espadaFerro.preco = 80;
    }

    // Cria as três fases do RPG: Floresta Sombria, Caverna dos Ossos e Castelo das Sombras.
    public Fase[] criarFasesPadrao() {
        CadastroMonstro cadastro = new CadastroMonstro();

        Monstro goblin = new Monstro();
        cadastro.cadastrar(goblin, "Goblin", 30, 6, 1, 20, 50);
        Monstro esqueleto = new Monstro();
        cadastro.cadastrar(esqueleto, "Esqueleto", 45, 9, 2, 40, 80);
        Monstro guardiao = new Monstro();
        cadastro.cadastrar(guardiao, "Guardião Sombrio", 75, 12, 3, 100, 200);

        Fase floresta = new Fase();
        floresta.nome = "Floresta Sombria";
        floresta.inimigo = goblin;

        Fase caverna = new Fase();
        caverna.nome = "Caverna dos Ossos";
        caverna.inimigo = esqueleto;

        Fase castelo = new Fase();
        castelo.nome = "Castelo das Sombras";
        castelo.inimigo = guardiao;

        Fase[] resultado = new Fase[3];
        resultado[0] = floresta;
        resultado[1] = caverna;
        resultado[2] = castelo;
        return resultado;
    }

    public void configurar(Heroi heroi, Fase[] fases) {
        this.heroi = heroi;
        this.fases = fases;
        this.faseAtual = 0;
        this.chefeDerrotado = false;
        this.emExecucao = true;
        if (heroi != null && heroi.inventario != null && heroi.inventario.pocaoPreferida == null) {
            heroi.inventario.pocaoPreferida = pocaoPequena;
        }
    }

    public void exibirBoasVindas() {
        System.out.println("=====================================");
        System.out.println(" " + titulo);
        System.out.println("=====================================");
        System.out.println("Bem-vindo, " + heroi.nome + "!");
        System.out.println();
        System.out.println("O Reino de Eldoria está ameaçado. Criaturas invadiram a Floresta Sombria,");
        System.out.println("a Caverna dos Ossos e o Castelo das Sombras, onde reina o temível Guardião Sombrio.");
        System.out.println("Seu objetivo: derrotar o Guardião Sombrio e salvar o reino.");
        System.out.println();
    }

    public void exibirMenu() {
        System.out.println("================================");
        System.out.println("RPG - ELDORIA");
        System.out.println("================================");
        System.out.println();
        System.out.println("1 - Ver status do herói");
        System.out.println("2 - Explorar / Lutar");
        System.out.println("3 - Abrir inventário");
        System.out.println("4 - Visitar loja");
        System.out.println("5 - Sair do jogo");
        System.out.println();
        System.out.print("Escolha uma opção: ");
    }

    // Lê um número do terminal. Entradas como "abc" ou "@" geram aviso e nova tentativa.
    // Se a entrada acabar, devolve 5 (sair) para o jogo não ficar preso em um laço.
    public int lerOpcao(Scanner scanner) {
        while (true) {
            if (!scanner.hasNextLine()) {
                return 5;
            }
            String linha = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linha);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida: \"" + linha + "\" não é um número. Tente novamente.");
                System.out.print("Escolha uma opção: ");
            }
        }
    }

    public void executarOpcao(int opcao, Scanner scanner) {
        switch (opcao) {
            case 1:
                impressora.imprimirHeroi(heroi);
                break;
            case 2:
                explorar(scanner);
                break;
            case 3:
                abrirInventario(scanner);
                break;
            case 4:
                visitarLoja(scanner);
                break;
            case 5:
                System.out.println("Saindo do jogo...");
                emExecucao = false;
                break;
            default:
                System.out.println("Opção inexistente: " + opcao + ". Escolha um número de 1 a 5.");
        }
    }

    public void iniciar(Scanner scanner) {
        exibirBoasVindas();

        while (emExecucao) {
            exibirMenu();
            int opcao = lerOpcao(scanner);
            executarOpcao(opcao, scanner);

            if (!heroi.estaVivo()) {
                emExecucao = false;
            }
            System.out.println();
        }

        if (chefeDerrotado) {
            exibirVitoria();
        } else if (!heroi.estaVivo()) {
            exibirGameOver();
        } else {
            System.out.println("Até a próxima jornada, " + heroi.nome + "!");
        }
    }

    public void explorar(Scanner scanner) {
        if (faseAtual >= fases.length) {
            System.out.println("Não há mais fases para explorar.");
            return;
        }
        Fase fase = fases[faseAtual];
        System.out.println();
        System.out.println("Você entra em: " + fase.nome);
        System.out.println("Um " + fase.inimigo.nome + " aparece!");

        boolean venceu = batalha.iniciarBatalha(heroi, fase.inimigo, escolherPocao(), scanner);
        if (venceu) {
            avancarFase();
        } else if (heroi.estaVivo()) {
            fase.inimigo.restaurarVida();
            System.out.println("Você voltou ao acampamento. O inimigo recuperou suas forças.");
        }
    }

    public void avancarFase() {
        if (fases == null || faseAtual >= fases.length) {
            return;
        }
        Fase fase = fases[faseAtual];
        if (fase.concluida) {
            return;
        }
        if (!batalha.entregarRecompensa(heroi, fase.inimigo)) {
            return;
        }

        int nivelAntes = heroi.nivel;
        heroi.verificarSubidaDeNivel();
        if (heroi.nivel > nivelAntes) {
            System.out.println("*** " + heroi.nome + " subiu para o nível " + heroi.nivel + "! ***");
        }

        fase.concluida = true;
        if (faseAtual == fases.length - 1) {
            chefeDerrotado = true;
            emExecucao = false;
        } else {
            faseAtual++;
            System.out.println("Nova fase desbloqueada: " + fases[faseAtual].nome);
        }
    }

    public Pocao escolherPocao() {
        if (heroi.inventario != null && heroi.inventario.pocaoPreferida != null) {
            return heroi.inventario.pocaoPreferida;
        }
        return pocaoPequena;
    }

    public void mostrarOuro() {
        System.out.println("Ouro disponível: " + heroi.ouro);
    }

    public void abrirInventario(Scanner scanner) {
        boolean abrindo = true;
        while (abrindo) {
            System.out.println();
            impressora.imprimirInventario(heroi);
            System.out.println("1 - Usar poção");
            System.out.println("0 - Voltar ao menu principal");
            System.out.print("Escolha uma opção: ");
            int opcao = lerOpcao(scanner);

            if (opcao == 1) {
                if (heroi.usarPocao(escolherPocao())) {
                    System.out.println("Você usou uma poção. Vida atual: " + heroi.vida + "/" + heroi.vidaMaxima);
                } else {
                    System.out.println("Não foi possível usar a poção (sem poções ou vida já completa).");
                }
            } else if (opcao == 0) {
                abrindo = false;
            } else {
                System.out.println("Opção inexistente.");
            }
        }
    }

    public void exibirProdutosLoja() {
        System.out.println("---------- LOJA ----------");
        mostrarOuro();
        System.out.println("1 - " + pocaoPequena.nome + " (cura " + pocaoPequena.pontosCura + ") - " + (int) pocaoPequena.preco + " de ouro");
        System.out.println("2 - " + pocaoGrande.nome + " (cura " + pocaoGrande.pontosCura + ") - " + (int) pocaoGrande.preco + " de ouro");
        System.out.println("3 - " + espadaMadeira.nome + " (+" + espadaMadeira.bonusAtaque + " de ataque) - " + (int) espadaMadeira.preco + " de ouro");
        System.out.println("4 - " + espadaFerro.nome + " (+" + espadaFerro.bonusAtaque + " de ataque) - " + (int) espadaFerro.preco + " de ouro");
        System.out.println("0 - Voltar ao menu principal");
        System.out.print("Escolha uma opção: ");
    }

    public void visitarLoja(Scanner scanner) {
        boolean naLoja = true;
        while (naLoja) {
            System.out.println();
            exibirProdutosLoja();
            int opcao = lerOpcao(scanner);
            boolean comprou;

            switch (opcao) {
                case 1:
                    comprou = loja.comprarPocao(heroi, pocaoPequena);
                    resultadoCompra(comprou, pocaoPequena.nome);
                    break;
                case 2:
                    comprou = loja.comprarPocao(heroi, pocaoGrande);
                    resultadoCompra(comprou, pocaoGrande.nome);
                    break;
                case 3:
                    comprou = loja.comprarArma(heroi, espadaMadeira);
                    resultadoCompra(comprou, espadaMadeira.nome);
                    break;
                case 4:
                    comprou = loja.comprarArma(heroi, espadaFerro);
                    resultadoCompra(comprou, espadaFerro.nome);
                    break;
                case 0:
                    naLoja = false;
                    break;
                default:
                    System.out.println("Opção inexistente.");
            }
        }
    }

    private void resultadoCompra(boolean comprou, String item) {
        if (comprou) {
            System.out.println("Compra realizada: " + item + ". Ouro restante: " + heroi.ouro);
        } else {
            System.out.println("Ouro insuficiente para comprar " + item + ".");
        }
    }

    public void exibirVitoria() {
        System.out.println("=====================================");
        System.out.println("PARABÉNS, HERÓI!");
        System.out.println("=====================================");
        System.out.println();
        System.out.println("Você derrotou o Guardião Sombrio!");
        System.out.println();
        System.out.println("O Reino de Eldoria foi salvo!");
        System.out.println();
        System.out.println("Obrigado por jogar.");
        System.out.println("=====================================");
    }

    public void exibirGameOver() {
        System.out.println("=====================================");
        System.out.println("GAME OVER");
        System.out.println("=====================================");
        System.out.println();
        System.out.println("Seu herói foi derrotado.");
        System.out.println();
        System.out.println("Sua jornada terminou...");
        System.out.println("=====================================");
    }
}

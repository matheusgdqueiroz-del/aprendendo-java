package rpg.dominio;

public class CadastroHeroi {

    public void cadastrar(Heroi heroi, String nome, int vidaMaxima, int ataque, int defesa) {
        if (heroi == null) {
            System.out.println("Erro: o herói não pode ser nulo.");
            return;
        }
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("Erro: o nome do herói não pode ser vazio.");
            return;
        }
        if (vidaMaxima <= 0) {
            System.out.println("Erro: a vida máxima deve ser maior que zero.");
            return;
        }
        if (ataque < 0) {
            System.out.println("Erro: o ataque não pode ser negativo.");
            return;
        }
        if (defesa < 0) {
            System.out.println("Erro: a defesa não pode ser negativa.");
            return;
        }

        heroi.nome = nome.trim();
        heroi.vidaMaxima = vidaMaxima;
        heroi.vida = vidaMaxima;
        heroi.ataque = ataque;
        heroi.defesa = defesa;
        heroi.nivel = 1;
        heroi.experiencia = 0;
        heroi.ouro = 30;

        Inventario inventario = new Inventario();
        inventario.quantidadePocoes = 2;
        heroi.inventario = inventario;
    }
}

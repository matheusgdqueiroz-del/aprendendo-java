package rpg.dominio;

public class Loja {

    // Preços são valores em ouro (inteiro); preços com fração são arredondados para cima.
    private int custoEmOuro(double preco) {
        return (int) Math.ceil(preco);
    }

    public boolean comprarPocao(Heroi heroi, Pocao pocao) {
        if (heroi == null || pocao == null) {
            return false;
        }
        if (pocao.preco < 0 || Double.isNaN(pocao.preco)) {
            System.out.println("Preço inválido.");
            return false;
        }
        int custo = custoEmOuro(pocao.preco);
        if (heroi.ouro < custo) {
            return false;
        }
        if (heroi.inventario == null) {
            heroi.inventario = new Inventario();
        }
        heroi.ouro -= custo;
        heroi.inventario.quantidadePocoes++;
        Pocao atual = heroi.inventario.pocaoPreferida;
        if (atual == null || pocao.pontosCura > atual.pontosCura) {
            heroi.inventario.pocaoPreferida = pocao;
        }
        return true;
    }

    public boolean comprarArma(Heroi heroi, Arma arma) {
        if (heroi == null || arma == null) {
            return false;
        }
        if (arma.preco < 0 || Double.isNaN(arma.preco)) {
            System.out.println("Preço inválido.");
            return false;
        }
        int custo = custoEmOuro(arma.preco);
        if (heroi.ouro < custo) {
            return false;
        }
        if (heroi.inventario == null) {
            heroi.inventario = new Inventario();
        }
        heroi.ouro -= custo;
        heroi.inventario.armaEquipada = arma;
        return true;
    }
}

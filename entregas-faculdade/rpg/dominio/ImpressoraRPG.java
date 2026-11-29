package rpg.dominio;

public class ImpressoraRPG {

    public void imprimirHeroi(Heroi heroi) {
        if (heroi == null) {
            System.out.println("Nenhum herói para exibir.");
            return;
        }
        System.out.println("Herói: " + heroi.nome);
        System.out.println("  Nível: " + heroi.nivel + " (experiência " + heroi.experiencia + "/" + (heroi.nivel * 100) + ")");
        System.out.println("  Vida: " + heroi.vida + "/" + heroi.vidaMaxima);
        System.out.println("  Ataque: " + heroi.calcularAtaqueTotal());
        System.out.println("  Defesa: " + heroi.defesa);
        System.out.println("  Ouro: " + heroi.ouro);
    }

    public void imprimirMonstro(Monstro monstro) {
        if (monstro == null) {
            System.out.println("Nenhum monstro para exibir.");
            return;
        }
        System.out.println("Monstro: " + monstro.nome);
        System.out.println("  Vida: " + monstro.vida);
        System.out.println("  Ataque: " + monstro.ataque);
        System.out.println("  Defesa: " + monstro.defesa);
        System.out.println("  Recompensa: " + monstro.ouroRecompensa + " de ouro e "
                + monstro.experienciaRecompensa + " de experiência");
    }

    public void imprimirInventario(Heroi heroi) {
        if (heroi == null) {
            System.out.println("Nenhum herói para exibir.");
            return;
        }
        System.out.println("Inventário de " + heroi.nome);
        if (heroi.inventario == null || heroi.inventario.armaEquipada == null) {
            System.out.println("  Arma equipada: Nenhuma arma equipada");
        } else {
            Arma arma = heroi.inventario.armaEquipada;
            System.out.println("  Arma equipada: " + arma.nome + " (+" + arma.bonusAtaque + " de ataque)");
        }
        int pocoes = heroi.inventario == null ? 0 : heroi.inventario.quantidadePocoes;
        System.out.println("  Poções: " + pocoes);
        System.out.println("  Ouro disponível: " + heroi.ouro);
    }
}

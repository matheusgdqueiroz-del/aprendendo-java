package rpg.dominio;

public class Heroi {
    public String nome;
    public int vida;
    public int vidaMaxima;
    public int ataque;
    public int defesa;
    public int nivel;
    public int experiencia;
    public int ouro;
    public Inventario inventario;

    public boolean estaVivo() {
        return vida > 0;
    }

    public int calcularAtaqueTotal() {
        if (inventario != null && inventario.armaEquipada != null) {
            return ataque + inventario.armaEquipada.bonusAtaque;
        }
        return ataque;
    }

    public int calcularDano(int defesaInimigo) {
        int dano = calcularAtaqueTotal() - defesaInimigo;
        if (dano < 1) {
            return 1;
        }
        return dano;
    }

    public void receberDano(int dano) {
        if (dano < 0) {
            return;
        }
        vida -= dano;
        if (vida < 0) {
            vida = 0;
        }
    }

    public void curar(int pontosDeCura) {
        if (pontosDeCura <= 0 || !estaVivo()) {
            return;
        }
        vida += pontosDeCura;
        if (vida > vidaMaxima) {
            vida = vidaMaxima;
        }
    }

    public String gerarResumo() {
        return nome + " | Nível " + nivel + " | Vida " + vida + "/" + vidaMaxima
                + " | Ataque " + calcularAtaqueTotal() + " | Defesa " + defesa;
    }

    public boolean usarPocao(Pocao pocao) {
        if (pocao == null || inventario == null || !estaVivo()) {
            return false;
        }
        if (inventario.quantidadePocoes <= 0) {
            return false;
        }
        if (vida >= vidaMaxima) {
            return false;
        }
        curar(pocao.pontosCura);
        inventario.quantidadePocoes--;
        return true;
    }

    public void receberRecompensa(Monstro monstro) {
        if (monstro == null || monstro.estaVivo() || monstro.recompensaEntregue) {
            return;
        }
        ouro += monstro.ouroRecompensa;
        experiencia += monstro.experienciaRecompensa;
        monstro.recompensaEntregue = true;
    }

    public void verificarSubidaDeNivel() {
        while (nivel > 0 && experiencia >= nivel * 100) {
            experiencia -= nivel * 100;
            nivel++;
            ataque += 3;
            vidaMaxima += 10;
            vida = vidaMaxima;
        }
    }
}

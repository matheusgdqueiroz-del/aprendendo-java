package rpg.dominio;

public class Monstro {

    public String nome;
    public int vida;
    public int ataque;
    public int defesa;
    public int ouroRecompensa;
    public int experienciaRecompensa;

    // Controle usado pelo jogo: vida original (para restaurar após uma fuga)
    // e se a recompensa desta vitória já foi entregue.
    public int vidaInicial;
    public boolean recompensaEntregue;

    public boolean estaVivo() {
        return vida > 0;
    }

    public int calcularDano(int defesaHeroi) {
        int dano = ataque - defesaHeroi;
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

    public void restaurarVida() {
        if (vidaInicial > 0) {
            vida = vidaInicial;
        }
    }

    public String gerarResumo() {
        return nome + " | Vida " + vida + " | Ataque " + ataque + " | Defesa " + defesa
                + " | Recompensa: " + ouroRecompensa + " de ouro e " + experienciaRecompensa + " de experiência";
    }
}

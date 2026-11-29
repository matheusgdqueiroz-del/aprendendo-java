package exerciciosPOO.test;

import exerciciosPOO.dominio.Carro;
import exerciciosPOO.dominio.Oficina;

public class OficinaTest47 {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        carro1.nome = "Civic";
        carro1.velocidadeAtual = 80.0;

        carro2.nome = "Fusca";
        carro2.velocidadeAtual = 40.0;

        System.out.println("Antes: " + carro1.nome + " = " + carro1.velocidadeAtual
                + " | " + carro2.nome + " = " + carro2.velocidadeAtual);

        Oficina oficina = new Oficina();
        oficina.trocarVelocidades(carro1, carro2);

        System.out.println("Depois: " + carro1.nome + " = " + carro1.velocidadeAtual
                + " | " + carro2.nome + " = " + carro2.velocidadeAtual);
    }
}

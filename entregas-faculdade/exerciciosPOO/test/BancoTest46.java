package exerciciosPOO.test;

import exerciciosPOO.dominio.Banco;
import exerciciosPOO.dominio.ContaBancaria;

public class BancoTest46 {
    public static void main(String[] args) {
        ContaBancaria origem = new ContaBancaria();
        ContaBancaria destino = new ContaBancaria();

        origem.titular = "Rafael";
        origem.saldo = 650.0;

        destino.titular = "Ana";
        destino.saldo = 500.0;

        Banco banco = new Banco();
        banco.transferir(origem, destino, 150.0);

        System.out.println(origem.titular + ": R$ " + origem.saldo);
        System.out.println(destino.titular + ": R$ " + destino.saldo);

        System.out.println("Tentando transferir mais do que o saldo:");
        banco.transferir(origem, destino, 5000.0);
    }
}

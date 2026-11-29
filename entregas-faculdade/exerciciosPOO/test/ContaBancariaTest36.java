package exerciciosPOO.test;

import exerciciosPOO.dominio.ContaBancaria;

public class ContaBancariaTest36 {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();
        conta.titular = "Rafael";
        conta.saldo = 300.0;

        System.out.println("Saldo antes: R$ " + conta.saldo);
        conta.depositar(200.0);
        System.out.println("Saldo depois: R$ " + conta.saldo);
    }
}

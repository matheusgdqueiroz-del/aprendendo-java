package exerciciosPOO.test;

import exerciciosPOO.dominio.ContaBancaria;

public class ContaBancariaTest37 {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();
        conta.titular = "Rafael";
        conta.saldo = 300.0;

        conta.sacar(100.0);
        System.out.println("Saldo após saque de 100: R$ " + conta.saldo);

        conta.sacar(1000.0);
        System.out.println("Saldo após tentativa de saque de 1000: R$ " + conta.saldo);
    }
}

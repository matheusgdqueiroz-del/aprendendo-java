package exerciciosPOO.test;

import exerciciosPOO.dominio.ContaBancaria;

public class ContaBancariaTest07 {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();
        conta.titular = "Rafael";
        conta.numeroConta = 1001;
        conta.saldo = 1500.0;

        System.out.println("Titular: " + conta.titular);
        System.out.println("Número da conta: " + conta.numeroConta);
        System.out.println("Saldo: " + conta.saldo);
    }
}

package exerciciosPOO.test;

import exerciciosPOO.dominio.ContaBancaria;

public class ContaBancariaTest17 {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();
        conta.titular = "Rafael";
        conta.saldo = 250.0;

        if (conta.temSaldo()) {
            System.out.println("A conta de " + conta.titular + " tem saldo");
        } else {
            System.out.println("A conta de " + conta.titular + " não tem saldo");
        }

        conta.saldo = 0;
        System.out.println("Com saldo zerado, temSaldo() = " + conta.temSaldo());
    }
}

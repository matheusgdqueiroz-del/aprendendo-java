package miniProjetoBancario.test;

import miniProjetoBancario.dominio.ContaBancaria;

public class ContaBancariaTest01 {
    public static void main(String[] args) {
        ContaBancaria conta01 = new ContaBancaria();
        ContaBancaria conta02 = new ContaBancaria();

        conta01.setTitular("Rafael");
        conta01.setNumeroConta(1001);

        conta02.setTitular("Ana");
        conta02.setNumeroConta(1002);

        conta01.depositar(1000.0);
        conta01.sacar(350.0);
        conta02.depositar(500.0);

        System.out.println("========== CONTA 01 ==========");
        conta01.exibirDados();
        System.out.println();
        System.out.println("========== CONTA 02 ==========");
        conta02.exibirDados();

        // Testando as validações: todas as operações abaixo devem ser rejeitadas
        System.out.println();
        System.out.println("---- Testando validações ----");
        conta01.depositar(-100);
        conta01.sacar(5000);
        conta02.depositar(0);
        conta02.sacar(-50);
        conta01.depositar(Double.NaN);
        conta01.sacar(Double.POSITIVE_INFINITY);
        conta01.setTitular("   ");
        conta02.setNumeroConta(0);

        System.out.println();
        System.out.println("Saldos após as operações inválidas (devem permanecer iguais):");
        System.out.println("Conta 01: R$ " + conta01.getSaldo());
        System.out.println("Conta 02: R$ " + conta02.getSaldo());

        /*
         * Tentativa de acesso direto ao saldo:
         *
         * conta01.saldo = 999999;
         *
         * Não compila: "saldo has private access in ContaBancaria".
         * O atributo é private e não existe setSaldo() público. O saldo só pode
         * mudar por operações autorizadas (depositar, sacar, transferir), que
         * aplicam as regras de negócio. Se houvesse setSaldo(), qualquer código
         * poderia "criar dinheiro" sem passar pelas validações.
         */

        // Desafio extra: transferência
        System.out.println();
        System.out.println("---- Desafio extra: transferência ----");
        conta01.transferir(conta02, 150.0);
        System.out.println("Rafael: R$ " + conta01.getSaldo());
        System.out.println("Ana: R$ " + conta02.getSaldo());

        conta01.transferir(null, 10.0);
        conta01.transferir(conta02, 100000.0);
    }
}

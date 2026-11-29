package miniProjetoBancario.dominio;

import java.util.Locale;

public class ContaBancaria {

    private String titular;
    private int numeroConta;
    private double saldo;

    public void setTitular(String titular) {
        if (titular == null || titular.trim().isEmpty()) {
            System.out.println("Erro: o titular não pode ser nulo, vazio ou conter apenas espaços.");
            return;
        }
        this.titular = titular;
    }

    public void setNumeroConta(int numeroConta) {
        if (numeroConta <= 0) {
            System.out.println("Erro: o número da conta precisa ser maior que zero.");
            return;
        }
        this.numeroConta = numeroConta;
    }

    // Não existe setSaldo(): o saldo só muda por depositar(), sacar() e transferir().

    public String getTitular() {
        return titular;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    private boolean valorValido(double valor) {
        return !Double.isNaN(valor) && !Double.isInfinite(valor) && valor > 0;
    }

    public void depositar(double valor) {
        if (!valorValido(valor)) {
            System.out.println("Erro: depósito inválido. O valor precisa ser positivo e finito.");
            return;
        }
        this.saldo += valor;
    }

    public void sacar(double valor) {
        if (!valorValido(valor)) {
            System.out.println("Erro: saque inválido. O valor precisa ser positivo e finito.");
            return;
        }
        if (valor > this.saldo) {
            System.out.println("Erro: saldo insuficiente para o saque.");
            return;
        }
        this.saldo -= valor;
    }

    public void exibirDados() {
        System.out.println("Titular: " + this.titular);
        System.out.println("Número da conta: " + this.numeroConta);
        System.out.println(String.format(Locale.of("pt", "BR"), "Saldo: R$ %,.2f", this.saldo));
    }

    // Desafio extra
    public void transferir(ContaBancaria destino, double valor) {
        if (destino == null) {
            System.out.println("Erro: a conta de destino não pode ser nula.");
            return;
        }
        if (!valorValido(valor)) {
            System.out.println("Erro: transferência inválida. O valor precisa ser positivo e finito.");
            return;
        }
        if (valor > this.saldo) {
            System.out.println("Erro: saldo insuficiente para a transferência.");
            return;
        }
        this.saldo -= valor;
        destino.saldo += valor;
    }
}

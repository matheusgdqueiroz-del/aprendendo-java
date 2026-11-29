package exerciciosPOO.test;

import exerciciosPOO.dominio.Carro;

public class CarroTest24 {
    public static void main(String[] args) {
        Carro carro = new Carro();
        carro.nome = "Civic";
        carro.velocidadeAtual = 95.0;

        String mensagem = carro.gerarMensagemMulta(60);
        System.out.println(mensagem);

        carro.velocidadeAtual = 40.0;
        System.out.println(carro.gerarMensagemMulta(60));
    }
}

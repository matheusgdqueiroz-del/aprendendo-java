package exerciciosPOO.dominio;

public class ImpressoraCarro {
    public void imprime(Carro carro) {
        System.out.println("Nome: " + carro.nome);
        System.out.println("Modelo: " + carro.modelo);
        System.out.println("Ano: " + carro.ano);
        System.out.println("Velocidade atual: " + carro.velocidadeAtual);
    }

    public void imprimir(Carro carro, int limiteDaVia) {
        imprime(carro);
        System.out.println("Limite da via: " + limiteDaVia);
        System.out.println(carro.gerarMensagemMulta(limiteDaVia));
    }
}

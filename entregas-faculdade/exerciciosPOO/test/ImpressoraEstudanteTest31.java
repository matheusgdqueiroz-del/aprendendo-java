package exerciciosPOO.test;

import exerciciosPOO.dominio.Estudante;
import exerciciosPOO.dominio.ImpressoraEstudante;

public class ImpressoraEstudanteTest31 {
    public static void main(String[] args) {
        Estudante estudante1 = new Estudante();
        Estudante estudante2 = new Estudante();

        estudante1.nome = "Matheus";
        estudante1.idade = 20;
        estudante1.sexo = 'M';

        estudante2.nome = "Ana";
        estudante2.idade = 22;
        estudante2.sexo = 'F';

        ImpressoraEstudante impressora = new ImpressoraEstudante();
        impressora.imprime(estudante1);
        System.out.println("---------------------");
        impressora.imprime(estudante2);
    }
}

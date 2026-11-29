package exerciciosPOO.test;

import exerciciosPOO.dominio.CadastroEstudante;
import exerciciosPOO.dominio.Estudante;
import exerciciosPOO.dominio.ImpressoraEstudante;

public class CadastroEstudanteTest41 {
    public static void main(String[] args) {
        Estudante estudante1 = new Estudante();
        Estudante estudante2 = new Estudante();

        CadastroEstudante cadastro = new CadastroEstudante();
        cadastro.cadastrar(estudante1, "Matheus", 20, 'M');
        cadastro.cadastrar(estudante2, "Ana", 22, 'F');

        ImpressoraEstudante impressora = new ImpressoraEstudante();
        impressora.imprime(estudante1);
        System.out.println("---------------------");
        impressora.imprime(estudante2);
    }
}

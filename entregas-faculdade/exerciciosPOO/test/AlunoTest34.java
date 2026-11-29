package exerciciosPOO.test;

import exerciciosPOO.dominio.Aluno;

public class AlunoTest34 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.nome = "Fernanda";
        aluno.nota1 = 6.0;
        aluno.nota2 = 6.5;

        System.out.print(aluno.nome + ": ");
        aluno.imprimirSituacao();
    }
}

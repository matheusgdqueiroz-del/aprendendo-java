package exerciciosPOO.test;

import exerciciosPOO.dominio.Aluno;

public class AlunoTest11 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.nome = "Ana";
        aluno.nota1 = 8.0;
        aluno.nota2 = 6.0;

        double media = aluno.calcularMedia();
        System.out.println("Média de " + aluno.nome + ": " + media);
    }
}

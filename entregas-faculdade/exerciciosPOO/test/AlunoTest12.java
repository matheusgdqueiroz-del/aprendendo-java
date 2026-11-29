package exerciciosPOO.test;

import exerciciosPOO.dominio.Aluno;

public class AlunoTest12 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.nome = "Bruno";
        aluno.nota1 = 7.5;
        aluno.nota2 = 8.5;

        if (aluno.isAprovado()) {
            System.out.println(aluno.nome + " foi aprovado");
        } else {
            System.out.println(aluno.nome + " foi reprovado");
        }
    }
}

package exerciciosPOO.test;

import exerciciosPOO.dominio.Aluno;

public class AlunoTest13 {
    public static void main(String[] args) {
        Aluno aprovado = new Aluno();
        Aluno recuperacao = new Aluno();
        Aluno reprovado = new Aluno();

        aprovado.nome = "Carla";
        aprovado.nota1 = 9.0;
        aprovado.nota2 = 8.0;

        recuperacao.nome = "Diego";
        recuperacao.nota1 = 6.0;
        recuperacao.nota2 = 5.0;

        reprovado.nome = "Elisa";
        reprovado.nota1 = 3.0;
        reprovado.nota2 = 4.0;

        System.out.println(aprovado.nome + ": " + aprovado.getSituacao());
        System.out.println(recuperacao.nome + ": " + recuperacao.getSituacao());
        System.out.println(reprovado.nome + ": " + reprovado.getSituacao());
    }
}

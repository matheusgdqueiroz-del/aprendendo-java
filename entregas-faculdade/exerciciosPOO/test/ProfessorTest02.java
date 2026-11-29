package exerciciosPOO.test;

import exerciciosPOO.dominio.Professor;

public class ProfessorTest02 {
    public static void main(String[] args) {
        Professor professor = new Professor();
        professor.nome = "Jailson";
        professor.idade = 38;
        professor.disciplina = "Java";
        professor.salario = 8500.0;

        System.out.println("Nome: " + professor.nome);
        System.out.println("Idade: " + professor.idade);
        System.out.println("Disciplina: " + professor.disciplina);
        System.out.println("Salário: " + professor.salario);
    }
}

package exerciciosPOO.test;

import exerciciosPOO.dominio.Pessoa;

public class PessoaTest25 {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa();
        pessoa.nome = "Lucas";
        pessoa.idade = 17;

        System.out.println(pessoa.nome + " é maior de idade? " + pessoa.isMaiorDeIdade(18));

        pessoa.idade = 18;
        System.out.println(pessoa.nome + " é maior de idade? " + pessoa.isMaiorDeIdade(18));
    }
}

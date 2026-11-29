package exerciciosPOO.test;

import exerciciosPOO.dominio.Animal;

public class AnimalTest08 {
    public static void main(String[] args) {
        Animal animal1 = new Animal();
        Animal animal2 = new Animal();

        animal1.nome = "Rex";
        animal1.especie = "Cachorro";
        animal1.idade = 4;

        animal2.nome = "Mimi";
        animal2.especie = "Gato";
        animal2.idade = 2;

        System.out.println(animal1.nome + " - " + animal1.especie + " - " + animal1.idade + " anos");
        System.out.println(animal2.nome + " - " + animal2.especie + " - " + animal2.idade + " anos");
    }
}

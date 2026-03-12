package ex1;

public class Main {
    public static void main(String[] args) {
        Gato gato1 = new Gato("Jack", 3);
        Gato gato2 = new Gato("Jorge", 5);

        System.out.println("Gato 1: " + gato1.getNome() + ", " + gato1.getIdade() + " anos.");
        gato1.miar();

        System.out.println("Gato 2: " + gato2.getNome() + ", " + gato2.getIdade() + " anos.");
        gato2.miar();
    }
}
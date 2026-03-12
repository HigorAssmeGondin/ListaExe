package ex3;

public class Main {
    public static void main(String[] args) {
        Gato meuGato = new Gato("Mingau", 2);
        
        System.out.println("Tentando definir idade para -5");
        meuGato.setIdade(-5); 
        
        System.out.println("Idade atual do gato: " + meuGato.getIdade());
    }
}
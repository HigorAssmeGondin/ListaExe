package ex4;

public class Main {
    public static void main(String[] args) {
        ContaB conta = new ContaB(100.0);
        
        conta.depositar(50.0);
        System.out.println("Saldo: " + conta.getSaldo());
        
        conta.sacar(200.0); 
        conta.sacar(30.0);
        
        System.out.println("Saldo final: " + conta.getSaldo());
    }
}
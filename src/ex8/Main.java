package ex8;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        ArrayList<Funcionario> equipe = new ArrayList<>();
        
        equipe.add(new Gerente("Ana", 5000.0, 2000.0));
        equipe.add(new Vendedor("Carlos", 2500.0, 800.0));

        for (Funcionario f : equipe) {
            System.out.println("Funcionario: " + f.nome + " | Salario Total: R$ " + f.calcularSalario());
        }
    }
}
package ex2;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Carro> carros = new ArrayList<>();
        carros.add(new Carro("Fiat", "Marea turbo"));
        carros.add(new Carro("Volkswagen", "Fusca"));
        carros.add(new Carro("Ford", "Ka"));

        for (Carro c : carros) {
            c.acelerar();
        }
    }
}
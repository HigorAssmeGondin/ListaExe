package ex6;

public class Main {
    public static void main(String[] args) {
        Carro c = new Carro("Honda", 2022, 4);
        Moto m = new Moto("Yamaha", 2023, 600);

        c.mostrarDetalhes();
        m.mostrarDetalhes();
    }
}

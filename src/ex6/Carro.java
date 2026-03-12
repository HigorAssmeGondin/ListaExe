package ex6;

public class Carro extends Veiculo {
    private int portas;

    public Carro(String marca, int ano, int portas) {
        super(marca, ano); 
        this.portas = portas;
    }

    public void mostrarDetalhes() {
        System.out.println("Carro: " + marca + ", Ano: " + ano + ", Portas: " + portas);
    }
}
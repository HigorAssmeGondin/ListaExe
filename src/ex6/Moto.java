package ex6;

public class Moto extends Veiculo {
    private int cilindradas;

    public Moto(String marca, int ano, int cilindradas) {
        super(marca, ano);
        this.cilindradas = cilindradas;
    }

    public void mostrarDetalhes() {
        System.out.println("Moto: " + marca + ", Ano: " + ano + ", CC: " + cilindradas);
    }
}
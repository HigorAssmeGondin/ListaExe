package ex2;

public class Carro {
    public String marca;
    public String modelo;
    public int velocidadeAtual;

    public Carro(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidadeAtual = 0;
    }

    public void acelerar() {
        this.velocidadeAtual += 100;
        System.out.println("O " + modelo + " acelerou. Velocidade: " + velocidadeAtual + " kmh");
    }
}
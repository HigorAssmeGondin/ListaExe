package ex3;

public class Gato {
    private String nome;
    private int idade;

    public Gato(String nome, int idade) {
        this.nome = nome;
        setIdade(idade); 
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        if (idade >= 0) {
            this.idade = idade;
        } else {
            System.out.println("Erro: Idade nao pode ser negativa");
        }
    }

    public int getIdade() {
        return idade;
    }
}
package ex57;

public class Main {
    public static void main(String[] args) {
        Animal[] animais = new Animal[3];
        animais[0] = new Cachorro("Charlote");
        animais[1] = new Gato("Jack");
        animais[2] = new Passaro("ZecaUrubu");

        for (Animal animal : animais) {
            animal.emitirSom(); 
        }
    }
}